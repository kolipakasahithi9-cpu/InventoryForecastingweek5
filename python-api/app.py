from flask import Flask, request, jsonify
import numpy as np
from sklearn.linear_model import LinearRegression

app = Flask(__name__)


@app.route("/")
def home():
    return "Inventory Forecasting API is running"


@app.route("/forecast", methods=["POST"])
def forecast():

    try:
        data = request.get_json()

        product_id = data.get("product_id")
        quantity = data.get("quantity")
        days = data.get("days", 7)

        if product_id is None or quantity is None:
            return jsonify({
                "error": "product_id and quantity are required"
            }), 400

        historical_demand = np.array([
            20, 22, 25, 23, 28,
            30, 29, 32, 35, 34
        ])

        X = np.arange(len(historical_demand)).reshape(-1, 1)
        y = historical_demand

        model = LinearRegression()
        model.fit(X, y)

        future_day = np.array([
            [len(historical_demand) + days]
        ])

        predicted_demand = model.predict(future_day)[0]

        predicted_demand = round(
            float(predicted_demand), 2
        )

        reorder_quantity = max(
            0,
            round(predicted_demand - float(quantity))
        )

        return jsonify({
            "product_id": product_id,
            "current_quantity": quantity,
            "forecast_days": days,
            "predicted_demand": predicted_demand,
            "reorder_quantity": reorder_quantity
        })

    except Exception as e:

        return jsonify({
            "error": str(e)
        }), 500


if __name__ == "__main__":
    app.run(
        host="127.0.0.1",
        port=5000,
        debug=True
    )