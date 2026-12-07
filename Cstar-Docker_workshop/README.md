# Log Report Dashboard

A lightweight web dashboard built with Python and Flask for viewing system log files and generating summary reports.

---

1. **Create the `Dockerfile`** in your project root directory with this configuration:**Step 7: Troubleshooting and Containerization Solution**

- **What happened when clicking "Generate Report"?**  
  The application crashed with a `PermissionError`.
- **Why did it crash?**  
  The app attempted to write the generated report directly to a restricted directory path on the host operating system where the user lacked administrative write permissions.
- **The Solution (Docker Isolation):**  
  By packaging the application inside a Docker container, the app runs within an isolated user and filesystem space. This safely handles file generation locally inside the container's own layer without hitting host-level permission restrictions.

**Containerization Setup Code & Instructions**

1. **Create the `Dockerfile`** in your project root directory with this configuration:
- **Python** 3.9 or higher
- **pip** (Python package manager)
- **Git**

---

## Getting Started

### Step 1: Clone the Repository

```bash
git clone https://github.com/anandhukrisb/CstarSession-Windows.git
cd CstarSession-Windows
```

---

### Step 2: Create a Virtual Environment

#### On Linux / macOS

```bash
python3 -m venv venv
source venv/bin/activate
```

#### On Windows (Command Prompt)

```cmd
python -m venv venv
venv\Scripts\activate
```

#### On Windows (PowerShell)

```powershell
python -m venv venv
venv\Scripts\Activate.ps1
```

> **Note:** If you get an error on PowerShell about execution policies, run this first:
> ```powershell
> Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
> ```

---

### Step 3: Install Dependencies

```bash
pip install -r requirements.txt
```

---

### Step 4: Run the Application

#### On Linux / macOS

```bash
python3 app.py
```

Or using the startup script:

```bash
chmod +x run.sh
./run.sh
```

#### On Windows

```cmd
python app.py
```

> **Note:** The `run.sh` script will **not work** on Windows as it is a Bash shell script.

---

### Step 5: Open in Browser

Navigate to: **http://localhost:5000**

You should see the Log Report Dashboard with system log entries displayed in a table.

---

## Features

- View system logs from multiple log files (`app.log`, `auth.log`, `system.log`)
- Generate a filtered summary report (removes DEBUG entries)
- Download the summary report as a text file

---

## Try This

1. Open the dashboard at `http://localhost:5000`
2. Browse the log entries in the table
3. Click the **"⚡ Generate Report"** button

**What happened?** Did it work? Did it crash? Why?

---

## Project Structure

```
CstarSession-Windows/
├── app.py                  ← Main Flask application
├── requirements.txt        ← Python dependencies
├── run.sh                  ← Bash startup script (Linux/macOS only)
├── data/
│   └── logs/
│       ├── app.log         ← Application logs
│       ├── auth.log        ← Authentication logs
│       └── system.log      ← System logs
├── templates/
│   └── index.html          ← Dashboard web page
└── static/
    ├── css/style.css       ← Stylesheet
    └── images/
        ├── logo.png        ← Dashboard logo
        └── Logo.PNG        ← Symlink to logo.png
```
**Step 7: Troubleshooting and Containerization Solution**

- **What happened when clicking "Generate Report"?**  
  The application crashed with a `PermissionError`.
- **Why did it crash?**  
  The app attempted to write the generated report directly to a restricted directory path on the host operating system where the user lacked administrative write permissions.
- **The Solution (Docker Isolation):**  
  By packaging the application inside a Docker container, the app runs within an isolated user and filesystem space. This safely handles file generation locally inside the container's own layer without hitting host-level permission restrictions.

**Containerization Setup Code & Instructions**

1. **Create the `Dockerfile`** in your project root directory with this configuration:

dockerfile
FROM python:3.9-slim
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY . .
EXPOSE 5000
CMD ["python", "app.py"]

2. **Build the Docker Image:**

bash
docker build -t log-dashboard .

3. **Run the Container:**

bash
docker run -p 5000:5000 log-dashboard

4. **Verify the Fix:**
Open your browser to `http://localhost:5000`, click **"⚡ Generate Report"**, and watch it generate successfully without throwing any permission errors inside the container.

