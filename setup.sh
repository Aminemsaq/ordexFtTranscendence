#!/usr/bin/env bash

# Colors for terminal output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
NC='\033[0m'

# 1. Define goinfre paths
export NVM_DIR="$HOME/goinfre/.nvm"
export PNPM_HOME="$HOME/goinfre/.pnpm"

# 2. Install NVM into goinfre
if [ ! -d "$NVM_DIR" ]; then
    echo -e "${GREEN}[*] Installing NVM to $NVM_DIR...${NC}"
    mkdir -p "$NVM_DIR"
    curl -o- https://raw.githubusercontent.com/nvm-sh/nvm/v0.39.7/install.sh | bash
else
    echo -e "${BLUE}[*] NVM is already installed in goinfre.${NC}"
fi

# 3. Load NVM into current session
[ -s "$NVM_DIR/nvm.sh" ] && \. "$NVM_DIR/nvm.sh"

# 4. Install & Use Node from .nvmrc
if [ -f ".nvmrc" ]; then
    echo -e "${GREEN}[*] Found .nvmrc. Installing and activating requested Node version...${NC}"
    nvm install
    nvm use
    nvm alias default $(cat .nvmrc)
else
    echo -e "${GREEN}[*] Installing Node v22...${NC}"
    nvm install 22
    nvm use 22
    nvm alias default 22
fi

# 5. Setup pnpm (stored inside goinfre)
echo -e "${GREEN}[*] Setting up pnpm inside goinfre...${NC}"
mkdir -p "$PNPM_HOME"
corepack enable
corepack prepare pnpm@latest --activate

# Configure pnpm store to live in goinfre (saves gigabytes of quota)
pnpm config set store-dir "$HOME/goinfre/.pnpm-store" global

# 6. Update .zshrc cleanly
ZSHRC="$HOME/.zshrc"

# Remove old NVM / PNPM lines targeting $HOME to prevent conflicts
sed -i '/export NVM_DIR="$HOME\/.nvm"/d' "$ZSHRC" 2>/dev/null || true
sed -i '/export PNPM_HOME="\/mnt\/homes/d' "$ZSHRC" 2>/dev/null || true

if ! grep -q 'NVM_DIR="$HOME/goinfre/.nvm"' "$ZSHRC"; then
    echo -e "${GREEN}[*] Updating $ZSHRC for Goinfre NVM & PNPM...${NC}"
    cat << 'EOF' >> "$ZSHRC"

# --- 42 Goinfre NVM, Node & PNPM Setup ---
export NVM_DIR="$HOME/goinfre/.nvm"
[ -s "$NVM_DIR/nvm.sh" ] && \. "$NVM_DIR/nvm.sh"
[ -s "$NVM_DIR/bash_completion" ] && \. "$NVM_DIR/bash_completion"

export PNPM_HOME="$HOME/goinfre/.pnpm"
case ":$PATH:" in
  *":$PNPM_HOME:"*) ;;
  *) export PATH="$PNPM_HOME:$PATH" ;;
esac

# Auto-switch Node version when opening shell or entering directory with .nvmrc
autoload -U add-zsh-hook
load-nvmrc() {
  local node_version="$(nvm version)"
  local nvmrc_path="$(nvm_find_nvmrc)"

  if [ -n "$nvmrc_path" ]; then
    local nvmrc_node_version="$(nvm version "$(cat "${nvmrc_path}")")"

    if [ "$nvmrc_node_version" = "N/A" ]; then
      nvm install
    elif [ "$nvmrc_node_version" != "$node_version" ]; then
      nvm use
    fi
  elif [ "$node_version" != "$(nvm version default)" ]; then
    nvm use default
  fi
}
add-zsh-hook chpwd load-nvmrc
load-nvmrc
# ------------------------------------------
EOF
else
    echo -e "${BLUE}[*] $ZSHRC is already configured for Goinfre.${NC}"
fi
# test for community
echo -e "${GREEN}[✔] Setup finished! Run 'source ~/.zshrc' to apply changes.${NC}"
