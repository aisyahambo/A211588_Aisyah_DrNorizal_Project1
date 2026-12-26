# A211588_Aisyah_DrNorizal_Project1 – SmartBill

**Course:** TM2213 Mobile Programming (UKM)
**Student:** Aisyah Binti Ambo (A211588)
**Instructor:** Dr Mohamad Norizal Bin Abdullah

## Project Description
SmartBill is an Android app, inspired by myTNB, that helps households understand their electricity bill. Users enter their monthly meter usage (kWh), and the app shows a step-by-step bill estimate based on the TNB domestic tariff, compares it with last month, keeps a bill history and gives energy-saving tips.

Project 1 builds on Lab 4: a multi-screen app using Jetpack Compose and Navigation Compose, with all screens sharing data through one ViewModel.

## SDG Theme
**SDG 7: Affordable and Clean Energy**

Many households only notice how much electricity they use when the bill arrives, and by then it is too late to save. Since July 2025, the TNB bill is split into energy, capacity, network and retail charges, which makes it harder to understand. SmartBill shows how kWh turns into Ringgit and gives tips to reduce usage, helping users keep electricity affordable and use energy more efficiently.

## Features
**5 screens**
1. **Home** – total amount due, latest bill, usage chart, quick actions, SDG 7 tip
2. **Meter Reading** – form to enter the billing period and kWh, with input validation
3. **Bill Calculation** – step-by-step charges, usage meter, comparison with last month, saving tip
4. **Bill History** – list of all bills with a summary (number of bills, average kWh, unpaid total)
5. **Bill Details** – bill statement with a Paid / Payment due banner and Mark as Paid

**Key concepts**
| Concept | Implementation |
|---|---|
| Navigation | Navigation Compose – 5 routes in an `enum`, `NavHost`, bottom navigation bar, `popUpTo` |
| Shared state | One `ViewModel` with a private `MutableStateFlow` and a public `StateFlow` |
| Add + display item | Saving a bill adds it to the shared list, so Home, History and Bill Details all update |
| Form state | `rememberSaveable` + `mutableStateOf` for the text fields |
| Theme | Custom Material 3 theme (colours, typography, shapes) |

## Tech Stack
Kotlin · Jetpack Compose · Material 3 · Navigation Compose · ViewModel · StateFlow

## Setup Instructions
1. Clone this repository and open it in **Android Studio**.
2. Click **Sync Now** to download the Gradle dependencies.
3. Run the app on an emulator or device (API 24+).

No database, internet or extra setup is needed. Data is kept in the ViewModel while the app is open.

## Video
Project 1 VSR (YouTube): https://youtu.be/7srvFIgQTVU

## Acknowledgement
Tariff rates are simplified from the TNB domestic tariff (July 2025) for estimation only. AI assistance (Claude) was used to help generate and explain code, fix errors and plan features. The code was studied, tested and modified by the student.
