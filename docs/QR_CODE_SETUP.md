# Google Authenticator Setup for Orbit & Chill

## QR Code for Your Friends

Use this URL to generate a QR code that your 4 friends can scan with Google Authenticator:

```
otpauth://totp/Orbit%20%26%20Chill?secret=NRXXEZLNEBUXA43VOJUXI4TJMVZA&issuer=OrbitAndChill&algorithm=SHA1&digits=6&period=30
```

## How to Generate the QR Code

### Option 1: Online QR Code Generator (Easiest)
1. Go to https://www.qr-code-generator.com/ or https://goqr.me/
2. Paste the URL above
3. Download the QR code image
4. Send it to your 4 friends

### Option 2: Manual Entry
If you don't want to use a QR code, your friends can manually add the account in Google Authenticator:

**Account Name:** Orbit & Chill
**Secret Key:** `NRXXEZLNEBUXA43VOJUXI4TJMVZA`
**Type:** Time-based

## How Your Friends Will Use It

1. **One-time setup:**
   - Open Google Authenticator app
   - Tap "+" to add a new account
   - Scan the QR code OR enter the secret key manually
   - The account "Orbit & Chill" will appear in their authenticator

2. **Every time they open the app:**
   - Open Orbit & Chill mobile app
   - They'll see a blurred screen with 6 digit boxes
   - Open Google Authenticator
   - Find "Orbit & Chill" entry
   - Enter the 6-digit code (changes every 30 seconds)
   - They're in!

## Session Duration

- Once authenticated, the session lasts **30 days (1 month)**
- After 30 days, they'll need to enter the code again

## Security Notes

- All 4 friends share the same secret key
- The code changes every 30 seconds
- The secret is: "orbitandchillinfernal" (Base32 encoded)
- You can change the secret in `AuthUser.kt` if needed

## Visual QR Code

Here's the data for the QR code - use any QR code generator to create an image:

```
otpauth://totp/Orbit%20%26%20Chill?secret=NRXXEZLNEBUXA43VOJUXI4TJMVZA&issuer=OrbitAndChill&algorithm=SHA1&digits=6&period=30
```

Save the QR code and share it securely with your friends!
