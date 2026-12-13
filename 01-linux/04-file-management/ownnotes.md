### 🎨 Meaning of the colours

|Colour	|Meaning|	Example from screenshot|
|---|---|---|
|Blue|	Directories|	home, etc, usr, var|
|Cyan (light blue)|	Symbolic links (shortcuts)|	bin, lib, lib64|
|Green background + blue text|	Other-writable directory|	data|
|Green background + black text|	Sticky and other-writable directory|	tmp|


<img src="./colours.png" alt="colours" width="500">

``` bash 
cd ..
```
will bring back to the `previous` directory

``` bash
pwd
```
Will give `present` working directory

- `mkdir robin` -> Make directory
- `rmdir robin` -> Delete directory only if it is `empty` else throw `error`
- `touch robinfile` -> Will create a file
- `rm robinfile` -> For removing a file, if file is not there shows error

Other ways also there for `deleting`

1. `rm -f robinfile` -> For removing a file force deletion
2. `rm -rf robin/` -> Delete directory and all the contents


|Command|	Meaning|
|---|---|
|`rm`	|Remove files/directories|
|`-r`	|Recursive – delete directory contents, including subdirectories|
|`-f`|	Force – don't prompt for confirmation|


if colour not able to see to `differentiate folders and files` do below command 

``` bash
ls -ltr
```

if you see `d` at the starting it is a `directory`
else it is a file

``` bash
cp robinfile shreefile
```
for `copying` and making new copy of it


``` bash
mv robinfile shreefile
```

for `renaming` the file use above command

``` bash
ls -ltr
```

- `l` = Long listing
- `t` = Time sorting
- `r` = Reverse order

For writing something we are going to use some utlity called `VI` or `VIM` 

He recommended `VIM` over `VI`

`VIM` is VI editor only but it has wrapper on top of `VI`

#### How to install it ?

``` bash
apt install vim
```

# VI Editor Shortcuts 

### Modes in VI Editor
- **Normal Mode** (default) – Used for navigation and command execution.
- **Insert Mode** – Used for text editing (press `i` to enter, `Esc` to exit).
- **Command Mode** – Used for saving, quitting, and searching (press `:` in Normal mode).

after inserting use `:wq!`
- `w` --> Save
- `q` --> Quit the file
- `!` = Force
- `:q!` = Exit without saving.
- `:wq!` = Force write and exit.

This will also create a new file we dont need to use `touch filename`
``` bash
vim demo.txt
```
Go through all the `notes` in readme.md file in Vi-shortcuts also



we can use something called as `less` which will be more interactive than `vim`

``` bash
apt install less
```
Some other important notes not teached yet 

# Linux Commands – File Operations

| Command | Full Purpose | Example |
|---|---|---|
| `grep` | Search for specific text in a file | `grep "ERROR" demo.txt` |
| `head` | Display the first 10 lines of a file | `head demo.txt` |
| `head -5` | Display the first 5 lines of a file | `head -5 demo.txt` |
| `tail` | Display the last 10 lines of a file | `tail demo.txt` |
| `tail -5` | Display the last 5 lines of a file | `tail -5 demo.txt` |
| `tail -f` | Continuously monitor a file for new content | `tail -f demo.txt` |
| `less` | Read a file page by page | `less demo.txt` |
| `wc` | Count lines, words and bytes in a file | `wc demo.txt` |
| `wc -l` | Count the number of lines | `wc -l demo.txt` |
| `wc -w` | Count the number of words | `wc -w demo.txt` |
| `wc -c` | Count the number of bytes | `wc -c demo.txt` |
| `grep -i` | Search text without case sensitivity | `grep -i "error" demo.txt` |
| `grep -n` | Display matching lines with line numbers | `grep -n "ERROR" demo.txt` |
| `grep -c` | Count matching lines | `grep -c "ERROR" demo.txt` |

## Practical Examples

### 1. Search for errors
```bash
grep "ERROR" demo.txt
```

### 2. Display first 10 lines
```bash
head demo.txt
```

### 3. Display last 10 lines
```bash
tail demo.txt
```

### 4. Monitor live logs
```bash
tail -f demo.txt
```

### 5. Read a large file page by page
```bash
less demo.txt
```

### 6. Count total lines
```bash
wc -l demo.txt
```

### 7. Count total error messages
```bash
grep -c "ERROR" demo.txt
```

## Important Shortcuts in Less

| Shortcut | Purpose |
|---|---|
| `Space` | Next page |
| `b` | Previous page |
| `/ERROR` | Search for ERROR |
| `n` | Next search result |
| `q` | Quit |

## DevOps Usage

These commands are commonly used for:
- Searching application errors.
- Monitoring server logs.
- Troubleshooting production issues.
- Checking application activity.
- Analysing log files.