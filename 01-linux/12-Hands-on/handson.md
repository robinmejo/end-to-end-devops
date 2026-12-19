# Linux Practice Topics

## 1. Grep on a Sample Log
- Learn how to use `grep` to filter specific error logs from large files.
- Retrieve logs from external storage using `curl` and `wget`.



## 2. Check and Restart a Service
- Learn to manage services using the `systemctl` command.
- List, stop, and start services such as `cron`.

## 3. Fix File Permissions
- Learn to manage file permissions for users, groups, and others using `chmod`.
- Understand symbolic and numeric permission formats.


#### Youtube info

- `Grep on a sample log`: You will learn how to use grep to filter for specific error logs in large files. The instructor demonstrates this process starting at (7:24:33), including techniques for retrieving logs from external storage using curl and wget.

- `Check and restart a service`: You will learn to manage services using the systemctl command. The instructor demonstrates how to list, stop, and start services (such as cron) at (3:46:05–3:47:55).
- `Fix file permissions`: The course covers how to manage file permissions for users, groups, and others using the chmod command. This is explained and demonstrated in depth starting at (2:54:25), including the use of symbolic and numbering formats (2:55:43).


Solutions : 

# Linux Practice – Commands and Answers

## 1. Grep on a Sample Log

**Create a sample log file:**
```bash
nano app.log
```

**Search for errors:**
```bash
grep "ERROR" app.log
```

**Search without case sensitivity:**
```bash
grep -i "error" app.log
```

**Display matching line numbers:**
```bash
grep -n "ERROR" app.log
```

**Download a log file:**
```bash
curl -O https://example.com/app.log
wget https://example.com/app.log
```

## 2. Check and Restart a Service

**Check service status:**
```bash
systemctl status cron
```

**Start a service:**
```bash
systemctl start cron
```

**Stop a service:**
```bash
systemctl stop cron
```

**Restart a service:**
```bash
systemctl restart cron
```

**List running services:**
```bash
systemctl list-units --type=service --state=running
```

## 3. Fix File Permissions

**Check file permissions:**
```bash
ls -l file.txt
```

**Symbolic permission format:**
```bash
chmod u+x file.txt
chmod g+w file.txt
chmod o-r file.txt
```

- `u` – Owner
- `g` – Group
- `o` – Others
- `a` – All users
- `+` – Add permission
- `-` – Remove permission
- `=` – Set permission

**Numeric permission format:**
```bash
chmod 755 file.txt
chmod 644 file.txt
chmod 700 file.txt
```

| Number | Permission |
|---|---|
| 7 | Read + Write + Execute (rwx) |
| 6 | Read + Write (rw-) |
| 5 | Read + Execute (r-x) |
| 4 | Read only (r--) |

**Examples:**
- `755` – Owner has full access; group and others have read and execute.
- `644` – Owner has read/write; group and others have read only.
- `700` – Only owner has full access.

