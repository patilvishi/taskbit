from flask import Flask, request, jsonify
from datetime import datetime

app = Flask(__name__)

@app.route('/prioritize', methods=['POST'])
def prioritize_tasks():
    tasks = request.json.get('tasks', [])
    prioritized = sorted(tasks, key=lambda t: (datetime.strptime(t['dueDate'], '%Y-%m-%d'), len(t['description'])))
    return jsonify(prioritized)

if __name__ == '__main__':
    app.run(port=5000)