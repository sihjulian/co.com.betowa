# Cómo subir este proyecto a GitHub

Este documento resume los pasos que he seguido y cómo completar la subida (push) a un repositorio remoto en GitHub.

Resumen de lo que hice localmente:
- Inicialicé un repositorio Git en la carpeta del proyecto.
- Creé la rama `main` y configuré identidad local de commit (`Initial Commit <noreply@localhost>`).
- Añadí todos los archivos y realicé el commit inicial.

Pasos para crear el repositorio remoto y subir el proyecto

1) Usando GitHub CLI (recomendado si lo tienes instalado y autenticado)

```bash
# (opcional) autenticar con token
export GITHUB_TOKEN="TU_PAT_CON_SCOPE_repo"
echo $GITHUB_TOKEN | gh auth login --with-token
# crear y pushear (repositorio en tu cuenta u organización)
GH_USER="TU_USUARIO_O_ORG"
REPO_NAME="co.com.betowa"
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa
gh repo create $GH_USER/$REPO_NAME --private --source=. --remote=origin --push --confirm
```

2) Si no tienes `gh` (método manual con HTTPS)

```bash
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa
# renombrar branch a main si es necesario
git branch -M main
# añadir remote (reemplaza TU_USUARIO por tu usuario de GitHub)
git remote add origin https://github.com/TU_USUARIO/co.com.betowa.git
# subir al remoto (te pedirá credenciales -> usar PAT como contraseña)
git push -u origin main
```

3) Si prefieres SSH

```bash
# generar clave si no tienes
ssh-keygen -t ed25519 -C "tu@correo.com" -f ~/.ssh/id_ed25519 -N ""
# añadir la clave pública a GitHub (Settings > SSH and GPG keys)
cat ~/.ssh/id_ed25519.pub
# luego en el proyecto
git remote add origin git@github.com:TU_USUARIO/co.com.betowa.git
git push -u origin main
```

Comprobaciones útiles

```bash
git status
git log --oneline -n 5
git remote -v
git ls-remote --heads origin
```

Solución de errores comunes
- "Authentication failed": use un Personal Access Token (PAT) en lugar de la contraseña para HTTPS.
- "Permission denied (publickey)": asegúrate de agregar tu clave pública SSH a GitHub y de haber añadido la clave al ssh-agent.
- "failed to push some refs": si el remoto tiene contenido, primero `git pull --rebase origin main` y resuelve conflictos.

Si quieres, puedo crear el repositorio remoto por ti si me proporcionas:
- tu usuario/organización de GitHub y un PAT con scope `repo` (o instalar y usar `gh` si prefieres no compartir el PAT).

---


