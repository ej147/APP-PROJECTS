import socket

udp_server = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
udp_server.bind(("127.0.0.1", 5002))
print("UDP server listening on port 5002...")

while True:
    message, addr = udp_server.recvfrom(1024)
    print(f"Received from {addr}: {message.decode()}")
    response = f"Server received: {message.decode()}"
    udp_server.sendto(response.encode(), addr)
