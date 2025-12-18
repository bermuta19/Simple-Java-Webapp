CREATE table ncurtis.InvasiveSpecies (
	ID int generated always as identity PRIMARY KEY,
	Park varchar(255) NOT NULL,
	Date DATE NOT NULL,
	Species varchar(255) NOT null,
	User int,
	ProvenInPark BOOLEAN not null
)
