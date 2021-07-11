#!/bin/sh
set -e

export DISPLAY=:0

rm -f /tmp/.X0-lock /tmp/.X11-unix/X0
Xvfb :0 -screen 0 "${SCREEN_SIZE:-1440x900}x24" +extension Composite +extension RANDR -nolisten tcp &
while [ ! -e /tmp/.X11-unix/X0 ]; do sleep 0.2; done

# Sans gestionnaire de fenêtres le focus suit la souris et JavaFX ferme les listes déroulantes à l'ouverture.
openbox >/dev/null 2>&1 &
# StageStyle.TRANSPARENT a besoin d'un compositeur, sinon les zones transparentes s'affichent en noir.
xcompmgr &
# Barre des tâches : rappelle une fenêtre réduite.
tint2 -c /etc/tint2rc >/dev/null 2>&1 &
x11vnc -display :0 -forever -shared -nopw -noxdamage -quiet -rfbport 5900 &
websockify --web /usr/share/novnc 6080 localhost:5900 >/dev/null 2>&1 &

# Fermer la fenêtre ne doit pas arrêter le conteneur : l'application est relancée.
while true; do
    java -Dprism.order=sw -Dprism.lcdtext=false -Duser.language=fr -Duser.country=FR -jar app.jar || true
    echo "Application fermée, relance dans 2 s..."
    sleep 2
done
