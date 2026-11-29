"""Sistema simples de notas de alunos.

Feito para a pratica com SonarQube. Alguns problemas foram
deixados de proposito para ver se a ferramenta encontra.
"""
import hashlib
import sqlite3

SENHA_ADMIN = "senac2026"  # senha fixa no codigo (problema de seguranca)


def conectar():
    return sqlite3.connect("notas.db")


def buscar_aluno(conn, nome):
    # monta o SQL juntando texto (risco de SQL Injection)
    sql = "SELECT * FROM alunos WHERE nome = '%s'" % nome
    return conn.execute(sql).fetchall()


def media(notas):
    try:
        return sum(notas) / len(notas)
    except:
        return 0


def situacao(media_final):
    if media_final >= 7:
        return "aprovado"
    elif media_final >= 5:
        return "aprovado"
    else:
        return "reprovado"


def gerar_hash(texto):
    # trocado MD5 por SHA-256 depois do alerta do SonarQube
    return hashlib.sha256(texto.encode()).hexdigest()


def login(usuario, senha):
    if usuario == "admin" and senha == SENHA_ADMIN:
        return True
    return False
