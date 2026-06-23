# USB Access Control

A Windows desktop application built in Java (Swing) that controls access to USB storage devices. It lets an authorised user enable or disable USB storage on the machine, protected behind a password login. Built to explore device-level security and how an operating system controls hardware access.

## How It Works

- Enables/disables USB mass-storage by setting the `Start` value of the Windows registry key
  `SYSTEM\CurrentControlSet\Services\USBSTOR` (via the JNA library).
- A password is set on first use, stored as a **SHA-256 hash** in the user's home folder — the raw password is never saved.
- Includes a registration/login interface and listens for USB device changes.

## Features

- Password-protected access (SHA-256 hashed, no plain-text storage)
- Enable or disable USB storage on demand
- Check current USB status
- Registration and login screens

## Tech Stack

- **Language:** Java (Swing GUI, built in NetBeans)
- **Native access:** JNA (`jna` and `jna-platform` 5.13.0) for Windows registry access
- **Database:** MySQL (used for user accounts)

## Getting Started

### Prerequisites
- **Windows** (the app edits the Windows registry, so it is Windows-only)
- Java Development Kit (JDK) 8 or later
- NetBeans IDE
- MySQL Server (for the user accounts)
- Administrator rights (editing the registry requires them)

### Running the project
1. Clone the repository:
   ```bash
   git clone https://github.com/madiamunzhedzi/USBAccessControl.git
   ```
2. Open the project in NetBeans (the JNA libraries are in the project).
3. Set up the MySQL database used for accounts and update the connection details in the source.
4. Run the application **as administrator** so it can modify the registry.

## What I Learned

This project taught me how a Java application can reach into the operating system using JNA, how Windows controls hardware through the registry, and how to store passwords securely using hashing rather than plain text.

## Note

Because this tool changes a system registry value, run it on a machine where you have permission to do so, and ideally test it in a safe environment first.

## Future Improvements

- [ ] Add a salt to the password hash for extra security
- [ ] Move database credentials into a config file
- [ ] Add logging of when USB access is enabled/disabled
