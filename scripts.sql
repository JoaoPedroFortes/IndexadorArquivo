create extension unaccent;

CREATE TABLE IF NOT EXISTS arquivo (
                                       id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                                       nome varchar(255),
    extensao varchar(255),
    caminho varchar(255),
    data_insercao timestamp,
    conteudo text,
    conteudo_tsv tsvector
    );



CREATE OR REPLACE FUNCTION arquivo_tsv_trigger() RETURNS trigger AS $$
begin
    new.conteudo_tsv :=
            to_tsvector('portuguese', coalesce(new.nome,'') || ' ' || coalesce(unaccent(new.conteudo), ''));
return new;
end
$$ LANGUAGE plpgsql;

CREATE TRIGGER tsvectorupdate BEFORE INSERT OR UPDATE ON arquivo FOR EACH ROW EXECUTE FUNCTION arquivo_tsv_trigger();


create index if not exists idx_arquivo_id on arquivo(id);
create index if not exists idx_aquivo_tsv on arquivo using GIN (conteudo_tsv);