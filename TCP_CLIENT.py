import socket
import threading

def tcp_client():
    client = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    client.connect(("127.0.0.1", 5001))
    
    filename = input("Enter file name to send: ")
    try:
        with open(filename, "rb") as f:
            data = f.read(1024)
            while data:
                client.send(data)
                data = f.read(1024)
        print("File sent successfully.")
    except FileNotFoundError:
        print("File not found!")
    
    client.close()

# Run client in a thread
client_thread = threading.Thread(target=tcp_client)
client_thread.start()
