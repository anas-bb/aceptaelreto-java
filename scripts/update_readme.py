import json
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
README = ROOT / "README.md"
DATA = ROOT / "problems.json"


def replace_region(text: str, start_marker: str, end_marker: str, replacement: str) -> str:
    start = text.index(start_marker) + len(start_marker)
    end = text.index(end_marker, start)
    return text[:start] + "\n" + replacement + "\n" + text[end:]


def main() -> None:
    problems = json.loads(DATA.read_text(encoding="utf-8"))
    problems.sort(key=lambda problem: problem["number"])

    solved = sum(problem["status"] == "Accepted" for problem in problems)
    total = f"{solved}"

    rows = [
        "| Nº | Título | Enunciado | Lenguaje | Estado | Fecha de resolución |",
        "|---:|---|---|---|---|---|",
    ]
    for problem in problems:
        number = f"{problem['number']:04d}"
        date = problem["resolved_date"] or "—"
        rows.append(
            f"| {number} | {problem['title']} | [Enunciado]({problem['url']}) | "
            f"{problem['language']} | {problem['status']} | {date} |"
        )

    readme = README.read_text(encoding="utf-8")
    readme = replace_region(readme, "<!-- TOTAL_START -->", "<!-- TOTAL_END -->", total)
    readme = replace_region(readme, "<!-- TABLE_START -->", "<!-- TABLE_END -->", "\n".join(rows))
    README.write_text(readme, encoding="utf-8")


if __name__ == "__main__":
    main()
