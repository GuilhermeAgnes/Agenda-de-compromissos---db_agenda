create table tb_contatos(
  id serial primary key,
  nome varchar(30),
  email varchar(100),
  celular varchar(15)
);

create table tb_locais(
  id serial primary key,
  nome varchar(60) not null,
  endereco varchar(150),
  nome_responsavel varchar(60),
  celular_responsavel varchar(15),
  email_responsavel varchar(100)
);

create table tb_compromissos(
  id serial primary key,
  id_contato int not null references tb_contatos(id),
  id_local int not null references tb_locais(id),
  data date not null,
  hora time not null,
  observacao varchar(255)
);
