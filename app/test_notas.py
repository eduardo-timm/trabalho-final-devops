import unittest

from notas import media, situacao


class TestNotas(unittest.TestCase):
    def test_media(self):
        self.assertEqual(media([6, 8, 10]), 8)

    def test_media_lista_vazia(self):
        self.assertEqual(media([]), 0)

    def test_situacao_aprovado(self):
        self.assertEqual(situacao(8), "aprovado")

    def test_situacao_reprovado(self):
        self.assertEqual(situacao(3), "reprovado")


if __name__ == "__main__":
    unittest.main()
