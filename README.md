# Perpetual Java Calendar
A professional Java application that acts as a digital version of a traditional paper diary. Unlike static calendars, this program can dynamically generate the layout for ANY year requested by the user.

## 🌟 Key Technical Feature
* **Infinite Range:** Not limited to a single year. Users can input any year (e.g., 1947, 2024, or 2050) to see a perfectly formatted calendar.
* **Leap Year Logic:** Integrated algorithm to correctly handle February 29th across centuries.
* **Grid Alignment:** Automatically calculates the starting weekday for any month to ensure the visual grid matches a real paper calendar.

## 🛠 How it Works
The project uses the following logic:
1. **Input:** The user enters the desired year.
2. **Calculation:** The program calculates the total days passed since a reference point to determine the starting day of January 1st.
3. **Rendering:** A nested loop structure prints the days 1-31 in a 7-column grid (Sun-Sat).

## 🚀 Presentation Guide
1. Open in **BlueJ**.
2. Compile and run the `main` method.
3. Input a year like **2026** to show it works for the future, then **2000** to show it handles leap centuries!
