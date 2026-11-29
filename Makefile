all: up

up:
	docker compose up --build -d

down:
	docker compose down

fclean:
	docker compose down
	docker volume rm -f docker volume rm -f ordex_db_data ordex_uploads

fclean-all:
	docker compose down -v

re: fclean up

.PHONY: all up down fclean re