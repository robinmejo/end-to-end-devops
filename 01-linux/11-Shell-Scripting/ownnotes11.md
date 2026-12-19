
`Shell scripting` means writing Linux commands inside a file and executing that file as a script instead of typing commands one by one.

```
touch first-shell-script.sh
```
Remember:
- cd / → Go to root directory.
- cd ~ → Go to current user's home directory.
- cd .. → Go one directory level up.
- cd - → Go to the previous directory.


## Alternatives to `man` Command

| Command | Purpose |
|---|---|
| `command --help` | Displays command usage and options |
| `whatis command` | Gives a short description |
| `which command` | Shows the command's executable path |
| `type command` | Tells you what type of command it is |

### Examples

```bash
ls --help
```

**Tip:** Use `--help` as an easy alternative to `man`.


```
man ls
```
Every linux machine will have this commmand


## Shebang (`#!/bin/bash`)

`#!/bin/bash` is called a **Shebang** (also known as a Hashbang).

It tells Linux which interpreter should execute the script.

### Breakdown

- `#!` → Shebang symbol.
- `/bin/bash` → Path to the Bash interpreter.

### Example

```bash
#!/bin/bash

echo "Hello Robin!"
```

### Execution

``` bash
chmod u+x first-shell-script.sh
```

```bash
./script.sh
```

Linux uses `/bin/bash` to execute the script.

**Remember:** Shebang specifies the interpreter for a script.


## Available Linux Shells

**Command:**
```bash
cat /etc/shells
```

**Output:**
```text
/bin/sh
/usr/bin/sh
/bin/bash
/usr/bin/bash
/bin/rbash
/usr/bin/rbash
/bin/dash
```

| Shell | Description | Usage |
|---|---|---|
| `sh` | Standard shell interface | Portable shell scripting |
| `bash` | Bourne Again Shell | Linux administration and scripting |
| `rbash` | Restricted Bash | Limited command execution for restricted users |
| `dash` | Debian Almquist Shell | Lightweight system scripts and POSIX scripting |

**Note:** `/etc/shells` lists valid login shells configured on the system.


![alt text](image.png)

prefer 
`#!/bin/bash` over `#!/bin/sh` because 

/bin/sh --> can link to /bin/dash by default 

on some operating systems like Ubuntu, causing bash-specific syntax to fail when shared across machines


### Useful History Shortcuts

| Command | Purpose |
|---|---|
| `!72` | Execute history entry 72 |
| `!!` | Execute the last command |
| `!cat` | Execute the most recent command starting with `cat` |
| `history` | Display command history |
| `history 10` | Display the last 10 commands |
| `history -c` | Clear current session history |
| `clear` | Clear the terminal screen |


![alt text](<DevOps Engineer Workflow and Tech Stack.png>)

![alt text](image-1.png)

use like this its very good practice

```
set -x
```


# Linux – `ps -ef` Command

## 1. What is `ps -ef`?

`ps -ef` displays all currently running processes on a Linux system.

```bash
ps -ef
```

## 2. Command Breakdown

| Part | Meaning |
|---|---|
| `ps` | Process Status – displays process information |
| `-e` | Displays all processes |
| `-f` | Full-format listing with detailed information |

## 3. Important Columns

| Column | Meaning |
|---|---|
| UID | User who started the process |
| PID | Process ID |
| PPID | Parent Process ID |
| C | CPU utilization indicator |
| STIME | Process start time |
| TTY | Terminal associated with process |
| TIME | CPU time consumed |
| CMD | Command that started the process |

## 4. Useful Commands

```bash
ps -ef                 # Show all processes
ps -ef | grep nginx    # Find nginx processes
ps -u robin            # Show Robin's processes
ps -p 250 -f           # Show details for PID 250
```

## 5. Remember

- `ps` = Process Status
- `-e` = Every process
- `-f` = Full format
- `PID` = Process ID
- `PPID` = Parent Process ID

**Use:** `ps -ef` is useful for checking running processes, identifying their owners and finding process IDs.

![alt text](<Linux Standard Streams Infographic.png>)


# Linux – AWK Command

## 1. What is AWK?

`awk` is a Linux text-processing command used to search, filter and extract specific columns from files or command output.

## 2. Example

Sample file: `employees.txt`

```text
Robin Infosys 50000
John TCS 40000
Alex Wipro 45000
```

### Extract columns

```bash
awk '{print $1}' employees.txt
```

Output: First column (Robin, John, Alex).

```bash
awk '{print $1, $2}' employees.txt
```

Output: First and second columns.

### Filter records

```bash
awk '$3 > 45000' employees.txt
```

Displays rows where the third column is greater than 45000.

## 3. Important AWK Terms

| Term | Meaning |
|---|---|
| `$0` | Entire line |
| `$1` | First column |
| `$2` | Second column |
| `$NF` | Last column |
| `NR` | Current line number |
| `NF` | Number of fields in current line |

## 4. Useful Commands

```bash
awk '{print $1}' file.txt    # First column
awk '{print $NF}' file.txt   # Last column
awk 'NR==2' file.txt         # Second line
awk 'NR>1' file.txt          # Skip first line
```

## 5. Interview Answer

AWK is a text-processing utility used to search, filter and extract specific fields from files or command output.

**Remember:** AWK = Extract and process columns from text.


![alt text](image-2.png)

```
 ps -ef | grep "su" | awk '{print $2}'
```

# Bash – set Commands

| Command | Meaning | Purpose |
|---|---|---|
| `set -x` | Debug mode | Displays commands before execution |
| `set -e` | Exit on error | Stops script when a command fails |
| `set -o` | Shell options | Displays available shell options |
| `set -o pipefail` | Pipeline error handling | Makes a pipeline fail if a command in it fails |

### Examples

```bash
set -x
set -e
set -o
set -o pipefail
```

**Remember:**
- `-x` = Debug
- `-e` = Exit on error
- `-o` = Shell options

#### `curl` is used to transfer data from URLs, download files, access APIs, and test HTTP requests.

Breakdown:
- `curl` → Fetches the log file from GitHub.
- `|` → Sends the fetched content to another command.
- `grep ERROR` → Displays only lines containing ERROR.

``` bash
curl https://raw.githubusercontent.com/iam-veeramalla/sandbox/main/log/dummylog01122022.log | grep ERROR
```

## curl vs wget

### Easy way to remember
- `curl` → APIs, HTTP requests, fetching data.
- `wget` → Downloading files from the internet.

### Examples

**1. curl – Fetch data**
```bash
curl https://example.com
```

**2. curl – Download a file**
```bash
curl -O https://example.com/file.txt
```

**3. wget – Download a file**
```bash
wget https://example.com/file.txt
```

**4. wget – Resume download**
```bash
wget -c https://example.com/file.zip
```

**Remember:** `curl` = Data transfer | `wget` = File download

| Option | Command | Meaning |
|---|---|---|
| `-O` | `curl` | Save with original filename |
| `-c` | `wget` | Continue interrupted download |

**Note:** `-O` is capital letter O, not zero (`0`).


# Linux – find Command

`find` is used to search for files and directories based on name, type and size.

### Examples

```bash
find /home -name "test.txt"  # Find by name
find . -type f               # Find files only
find . -type d               # Find directories only
find . -name "*.log"         # Find log files
find . -size +10M            # Find files larger than 10 MB
```

### Important Options

| Option | Meaning |
|---|---|
| `-name` | Search by name |
| `-type f` | Files only |
| `-type d` | Directories only |
| `-size` | Search by size |
| `.` | Current directory |
| `/` | Root directory |

**Interview:** `find` searches for files and directories based on specified criteria.


## Linux – find File Size Options

| Unit | Meaning |
|---|---|
| `c` | Bytes |
| `k` | Kilobytes |
| `M` | Megabytes |
| `G` | Gigabytes |

### Examples

```bash
find . -size +10k    # Larger than 10 KB
find . -size +10M    # Larger than 10 MB
find . -size +1G     # Larger than 1 GB
find . -size -500M   # Smaller than 500 MB
find . -size 100M    # Size between 99M and 100M
```

### Remember

- `+` = Greater than
- `-` = Less than
- No sign = Rounded-up size range


# Bash Shell – if-else

`if-else` is used to make decisions based on conditions.

## 1. Basic Syntax

```bash
if [ condition ]; then
    # If condition is true
else
    # If condition is false
fi
```

## 2. Example

```bash
#!/bin/bash

age=25

if [ $age -ge 18 ]; then
    echo "Eligible to vote"
else
    echo "Not eligible to vote"
fi
```

## 3. if-elif-else

```bash
#!/bin/bash

marks=75

if [ $marks -ge 90 ]; then
    echo "Grade A"
elif [ $marks -ge 60 ]; then
    echo "Grade B"
else
    echo "Grade C"
fi
```

## 4. Comparison Operators

| Operator | Meaning |
|---|---|
| `-eq` | Equal to |
| `-ne` | Not equal to |
| `-gt` | Greater than |
| `-lt` | Less than |
| `-ge` | Greater than or equal |
| `-le` | Less than or equal |

## 5. Remember

- `if` → Checks condition
- `then` → Executes if true
- `elif` → Checks another condition
- `else` → Executes if false
- `fi` → Ends the if statement

**Interview:** `if-else` is used for conditional execution based on whether a condition is true or false.


# Bash Shell – For Loop

`for` loop is used to execute a set of commands repeatedly for a list of values.

## Syntax

```bash
for variable in list
do
    # Commands
done
```

## Example

```bash
#!/bin/bash

for i in {1..100}
do
    echo "Number: $i"
done
```

**Output:**
```text
Number: 1
Number: 2
Number: 3
Number: 4
Number: 5
```

**Remember:**
- `for` → Starts the loop
- `in` → Specifies values
- `do` → Starts commands
- `done` → Ends the loop

**Interview:** A for loop executes commands repeatedly for each item in a list.


# Bash Shell – While Loop

`while` loop executes commands repeatedly as long as a condition is true.

## Syntax

```bash
while [ condition ]
do
    # Commands
done
```

## Example

```bash
#!/bin/bash

i=1

while [ $i -le 5 ]
do
    echo "Number: $i"
    i=$((i + 1))
done
```

**Output:**
```text
Number: 1
Number: 2
Number: 3
Number: 4
Number: 5
```

**Remember:**
- `while` → Checks condition
- `do` → Starts commands
- `done` → Ends the loop
- `i=$((i + 1))` → Increments the value

**Interview:** A while loop executes commands repeatedly as long as the given condition is true.


In Vim, follow these steps to delete all content in a .sh file:
1. Press Esc to enter Normal mode.
2. Type `:%d`
3. Press Enter.