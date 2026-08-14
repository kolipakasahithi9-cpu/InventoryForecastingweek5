import pandas as pd
from sklearn.linear_model import LinearRegression

# Read inventory CSV
data = pd.read_csv("data/inventory.csv")

# Convert date to datetime
data["date"] = pd.to_datetime(data["date"])

# Select Laptop data
laptop_data = data[
    data["product_name"] == "Laptop"
].copy()

# Sort by date
laptop_data = laptop_data.sort_values("date")

# Create day number
laptop_data["day"] = range(
    1,
    len(laptop_data) + 1
)

print("Laptop Sales History:")
print(
    laptop_data[
        ["date", "sales", "stock", "day"]
    ]
)

# Input
X = laptop_data[["day"]]

# Target
y = laptop_data["sales"]

# Create model
model = LinearRegression()

# Train model
model.fit(X, y)
# Predict next 7 days
future_days = pd.DataFrame({
    "day": range(
        len(laptop_data) + 1,
        len(laptop_data) + 8
    )
})

predictions = model.predict(future_days)

# Create forecast table
forecast = pd.DataFrame({
    "day": future_days["day"],
    "predicted_sales": predictions.round().astype(int)
})

print("\nFuture Sales Forecast:")
print(forecast)

print("\nModel trained successfully!")

forecast.to_csv(
    "data/forecast.csv",
    index=False
)

print("\nForecast saved successfully!")

# Get latest stock
current_stock = int(
    laptop_data.iloc[-1]["stock"]
)

# Calculate average predicted demand
average_demand = forecast[
    "predicted_sales"
].mean()

print("\nCurrent Stock:", current_stock)

print(
    "Average Forecasted Sales:",
    round(average_demand, 2)
)

if current_stock < average_demand:

    reorder_quantity = round(
        average_demand - current_stock
    )

    print(
        "WARNING: Stock may be insufficient."
    )

    print(
        "Recommended Reorder Quantity:",
        reorder_quantity
    )

else:

    print(
        "Stock level is sufficient."
    )