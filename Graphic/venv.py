import pandas as pd
import matplotlib.pyplot as plt

df = pd.read_csv("benchmark_results.csv")

for algo in df["algorithm"].unique():
    subset = df[df["algorithm"] == algo]
    plt.plot(subset["n"], subset["time_ms"], marker="o", label=algo)

plt.xlabel("Input Size (n)")
plt.ylabel("Execution Time (ms)")
plt.title("HeapSort vs SelectionSort Performance")
plt.legend()
plt.grid(True)
plt.savefig("comparison_plot.png", dpi=300)
plt.show()
