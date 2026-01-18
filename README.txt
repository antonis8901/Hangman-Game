Hangman Game with UI.
Upon reaching 6 wrong guesses, user losses.
TextArea showcasing the wrong letters.
When completed, window pop-up to input data that gets passed in a database.


Database blueprint :
CREATE TABLE "UserScore" (
	"id"	INTEGER,
	"username"	TEXT NOT NULL,
	"score"	INTEGER NOT NULL,
	"date"	TEXT NOT NULL,
	PRIMARY KEY("id" AUTOINCREMENT)
);

User filepath , database and image folder not included.