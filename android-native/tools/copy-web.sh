#!/usr/bin/env bash
# Compila el tablero (frontend/) y la copia a la app Android (app/src/main/assets/web). Córrelo antes de generar el APK.
set -euo pipefail
cd "$(dirname "$0")/../../frontend"
yarn build
rm -rf ../android-native/app/src/main/assets/web
mkdir -p ../android-native/app/src/main/assets
cp -r build ../android-native/app/src/main/assets/web
# El modelo truck.glb, draco y basis no los usa el tablero (el camión se dibuja con Three.js): fuera del APK.
rm -rf ../android-native/app/src/main/assets/web/models ../android-native/app/src/main/assets/web/draco ../android-native/app/src/main/assets/web/basis
