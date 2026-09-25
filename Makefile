setup:
	./setup.sh
	@echo "Setup completed! Please run: source ~/.zshrc"

build:
	docker compose build backend

db:
	docker compose up -d db

up:
	docker compose up --build -d

down:
	docker compose down

nukedb:
	docker compose down -v