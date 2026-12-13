# User Management in Linux

## Introduction to User Management in Linux
Linux is a multi-user operating system, meaning multiple users can operate on a system simultaneously. Proper user management ensures security, controlled access, and system integrity. 

Key files involved in user management:
- `/etc/passwd` – Stores user account details.
- `/etc/shadow` – Stores encrypted user passwords.
- `/etc/group` – Stores group information.
- `/etc/gshadow` – Stores secure group details.

## Creating Users in Linux
To create a new user in Linux, use:

### `useradd` Command (For most Linux distributions)
```bash
useradd username
```
This creates a user without a home directory.

To create a user with a home directory:
```bash
useradd -m username
```
`-m` 👉 Creates a home directory
To specify a shell:
```bash
useradd -s /bin/bash username
```

|Part|	Meaning|
|---|---|
|`useradd`	|Creates a new user|
|`-s`	|Specifies the login shell|
|`/bin/bash`	|Sets Bash as the user's login shell|
|`username`|	Name of the new user|

### `adduser` Command (For Debian-based systems)
```bash
adduser username
```
This is an interactive command that asks for a password and additional details.

## Managing User Passwords
To set or change a user’s password:
```bash
passwd username
```

### Enforcing Password Policies
- **Password expiration**: Set password expiry days
  ```bash
  chage -M 90 username
  ```
- **Lock a user account**
  ```bash
  passwd -l username
  ```
- **Unlock a user account**
  ```bash
  passwd -u username
  ```
How to verify it 
```  
passwd -S shree
```
Example Output -> `shree L 2026-12-13 0 99999 7 -1`

| Status | Meaning | Command |
|---|---|---|
| `L` | Password is Locked | `passwd -l shree` |
| `P` | Password is set and usable | `passwd shree` |
| `NP` | No password is set | `passwd -d shree` |

## Modifying Users
Modify an existing user with `usermod`:
- Change the username:
  ```bash
  usermod -l new_username old_username
  ```
- Change the home directory:
  ```bash
  usermod -d /new/home/directory -m username
  ```

  To Change both username and home directory 
  ``` bash
  usermod -l new_username -d /home/new_username -m old_username
  ```
- Change the default shell:
  ```bash
  usermod -s /bin/zsh username
  ```

## Deleting Users
To remove a user but keep their home directory:
```bash
userdel username
```
To remove a user and their home directory:
```bash
userdel -r username
```

| Command | Meaning |
|---|---|
| `ls -ld /home/shree` | Check whether the old directory exists |
| `rm -r /home/shree` | Delete the old directory and its contents |
| `ls /home/` | List available home directories |


## Working with Groups
### Creating Groups
```bash
groupadd groupname
```

### Adding Users to Groups
```bash
usermod -aG groupname username
```

### Viewing Group Memberships
```bash
groups username
```

### Changing Primary Group
```bash
usermod -g new_primary_group username
```

## Sudo Access and Privilege Escalation
### Adding a User to Sudo Group
On Debian-based systems:
```bash
usermod -aG sudo username
```
On RHEL-based systems:
```bash
usermod -aG wheel username
```

### Granting Specific Commands with Sudo
Edit the sudoers file:
```bash
visudo
```
Then add:
```bash
username ALL=(ALL) NOPASSWD: /path/to/command
```
