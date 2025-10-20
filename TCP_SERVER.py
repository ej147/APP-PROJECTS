import socket
import threading

def handle_client(client_socket):
    filename = "received_file.txt"
    with open(filename, "wb") as f:
        while True:
            data = client_socket.recv(1024)
            if not data:
                break
            f.write(data)
    print(f"File saved as {filename}")
    client_socket.close()

def tcp_server():
    server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    server.bind(("127.0.0.1", 5001))
    server.listen(5)
    print("Server listening on port 5001...")
    
    while True:
        client_socket, addr = server.accept()
        print(f"Connection from {addr}")
        client_thread = threading.Thread(target=handle_client, args=(client_socket,))
        client_thread.start()

# Run server in a thread
server_thread = threading.Thread(target=tcp_server)
server_thread.start()
