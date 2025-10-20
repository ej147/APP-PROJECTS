import multiprocessing
import random

def generate_temperatures(queue, region_id):
    """Simulate 5 temperature readings for a region."""
    temps = [round(random.uniform(20, 40), 2) for _ in range(5)]
    print(f"Region {region_id} temperatures:", temps)
    queue.put(temps)  #
if __name__ == "__main__":
    queue = multiprocessing.Queue()
    processes = []
    for region in range(1, 5):
        p = multiprocessing.Process(target=generate_temperatures, args=(queue, region))
        processes.append(p)
        p.start()
    all_temps = []
    for _ in range(4):
        all_temps.extend(queue.get())  

    for p in processes:
        p.join()
    average_temp = sum(all_temps) / len(all_temps)
    print("Average temperature across all regions:", round(average_temp, 2))
