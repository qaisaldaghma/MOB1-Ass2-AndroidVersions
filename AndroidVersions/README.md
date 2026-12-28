# Android Versions App

**Course:** Mobile App Development 1  
**Assignment:** Assignment 2 — Android Versions App  
**Student:** Qais Aldaghma (ID: 1320230835)  
**Instructor:** Ibrahim O. Kaware

## Overview
An Android application built with Java and XML that showcases 12 Android releases (from Donut 1.6 to Oreo 8.1) using `RecyclerView`, `CardView`, and `ConstraintLayout`.

## Implemented Features
- **RecyclerView with LinearLayoutManager:** Displays the 12 Android versions vertically in a smooth scrolling list.
- **Custom Responsive Card Layout:** Uses `CardView` as the root element with an inner `ConstraintLayout` containing the version logo (`ImageView`), code name (`TextView`), and version number (`TextView`).
- **Local Drawable Resources:** Includes 12 local Android version logos stored in `res/drawable`.
- **Item Click Handling:** Clicking any card displays a `Snackbar` showing the selected code name and version number (e.g., `You selected: Lollipop (5.0 - 5.1.1)`) with an `OK` action.
- **Alternate Row Colors:** Alternates card background colors between white and light blue (`#E3F2FD`) for better readability.
- **Dynamic Sorting:** Includes a Sort button that cycles through default (version ascending), alphabetical (A–Z, properly handling accented names like *Éclair*), and version descending.
- **Real-Time Search:** Includes a search bar to filter the list instantly by code name or version number.

## Project Structure
- `AndroidVersion.java` — Data model holding `imageResId`, `codeName`, and `version`.
- `VersionAdapter.java` — Custom `RecyclerView.Adapter` binding data, alternating row colors, and handling item clicks.
- `MainActivity.java` — Initializes the dataset, configures the `RecyclerView`, and handles `Snackbar` feedback, sorting, and live search.
- `res/layout/activity_main.xml` — Main screen layout with header, search bar, sort button, and `RecyclerView`.
- `res/layout/item_version.xml` — Custom `CardView` + `ConstraintLayout` item layout.