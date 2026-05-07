import socket
import time

clients = [('localhost', 5001), ('localhost', 5002)]

def get_time():
    return time.time()

server = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
server.bind(('localhost', 5000))
server.listen(len(clients))

print("Master running...")

client_sockets = []
times = []

# Accept connections
for i in range(len(clients)):
    conn, addr = server.accept()
    client_sockets.append(conn)

# Collect time from clients
for conn in client_sockets:
    conn.send(b"TIME")
    t = float(conn.recv(1024).decode())
    times.append(t)

# Include master time
master_time = get_time()
times.append(master_time)

avg_time = sum(times) / len(times)

print("Average time:", avg_time)

# Send adjustment
for i, conn in enumerate(client_sockets):
    diff = avg_time - times[i]
    conn.send(str(diff).encode())

print("Synchronization done.")
