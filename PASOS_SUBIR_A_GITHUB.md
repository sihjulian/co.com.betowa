# Pasos para subir el proyecto a GitHub

## Prerequisitos
- Tener una cuenta en GitHub: https://github.com
- Tener Git instalado en tu máquina

## Opción 1: Usando GitHub CLI (Recomendado)

Si tienes `gh` instalado:

```bash
# Instalar GitHub CLI (si no lo tienes)
# En Debian/Ubuntu:
sudo apt-get install gh

# Autenticarte
gh auth login

# Seleccionar:
# - GitHub.com
# - HTTPS
# - Authentication token

# Navega al proyecto
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa

# Crear y pushear el repositorio
gh repo create co.com.betowa --private --source=. --remote=origin --push
```

## Opción 2: Método Manual (HTTPS)

### Paso 1: Crear el repositorio en GitHub
1. Ve a https://github.com/new
2. Nombre: `co.com.betowa`
3. Descripción: "Proyecto de automatización QA Betowa con Serenity BDD"
4. Selecciona: Private (privado)
5. Click en "Create repository"

### Paso 2: Añadir el remote y pushear

```bash
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa

# Reemplaza TU_USUARIO con tu usuario de GitHub
git remote add origin https://github.com/TU_USUARIO/co.com.betowa.git
git branch -M main
git push -u origin main
```

### Paso 3: Autenticación
- Si te pide credenciales:
  - Usuario: tu usuario de GitHub
  - Contraseña: **NO uses tu contraseña**, usa un Personal Access Token (PAT)

#### Cómo crear un PAT:
1. GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. Click en "Generate new token"
3. Dale un nombre descriptivo
4. Selecciona scopes: `repo` (acceso completo a repositorios privados y públicos)
5. Click en "Generate token"
6. **Copia el token** (solo lo verás una vez)
7. Úsalo como contraseña en el prompt de Git

## Opción 3: Usando SSH (si ya tienes claves SSH)

```bash
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa

# Crear el repositorio en GitHub primero (como en Opción 2, Paso 1)

# Luego:
git remote add origin git@github.com:TU_USUARIO/co.com.betowa.git
git branch -M main
git push -u origin main
```

## Verificar que se subió correctamente

```bash
# Verificar el remoto
git remote -v

# Verificar los logs
git log --oneline

# Ver referencias remotas
git ls-remote origin
```

## Comando rápido para verificar todo

```bash
cd /home/julian/Desktop/taller_automatizacion/co.com.betowa
git status
git remote -v
git branch -a
```

---

**Problema común**: Si recuerda el error "fatal: remote origin already exists", ejecuta:
```bash
git remote remove origin
```
Y luego vuelve a agregar el remoto correcto.

