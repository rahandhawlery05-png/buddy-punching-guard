# buddy-punching-guard — step-up check for workers

Asks a worker for a face check only when a risk rule fires, so most sessions are never interrupted.

Early and small. The flow works end to end in the sample, but expect rough edges.

## Recipes

### 1. Run it

Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`). Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Run it on a real arm64 phone. The emulator camera is not good enough for liveness. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

### 2. Change the threshold

Edit `Policy.kt`. The match limit is 0.78 and liveness is 0.50. Move them in small steps and re-test with the same photos each time.

### 3. Adapt it to your own worker flow

Clocks workers in at the site gate and gives the safety officer a roll of who is on site. Change the strings and the decision callback; the engine calls stay the same. Dust on the lens will quietly ruin your accuracy. Put a wipe on the cleaning checklist.

### 4. Hook it up to something

The decision comes back as plain Kotlin, so wiring it to a door, a server or another screen is a few lines. For a complete verification service with documents, see https://github.com/faceonlive/idv-agent.

## Credit

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).
