"""
Скриншоты для отчётов Папояна А.А. (вариант 5 — Authors + Blogs):
  • живые страницы Aurora Blogs (Tomcat на :8080/blogs/);
  • mock-окна pgAdmin (Query Tool, authors, blogs);
  • ER-диаграмма БД blogs_jee;
  • mock Eclipse IDE с открытым BlogDbDAO;
  • mock New Dynamic Web Project wizard;
  • mock истории Git.
"""
import os
import subprocess
from pathlib import Path

CHROME = r'C:\Program Files\Google\Chrome\Application\chrome.exe'
ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / 'screenshots'
MOCKS = Path(__file__).resolve().parent / 'mocks'
OUT.mkdir(parents=True, exist_ok=True)


def shoot(url: str, fname: str, w: int = 1440, h: int = 900, wait_ms: int = 1800):
    out = OUT / fname
    if out.exists():
        out.unlink()
    args = [
        CHROME, '--headless=new', '--no-sandbox', '--disable-gpu',
        '--hide-scrollbars',
        f'--window-size={w},{h}',
        f'--virtual-time-budget={wait_ms}',
        f'--screenshot={out}',
        url,
    ]
    res = subprocess.run(args, capture_output=True, text=True, timeout=30)
    if not out.exists():
        raise RuntimeError(f'shot failed: {url}\n{res.stderr}')
    size_kb = out.stat().st_size // 1024
    print(f'  {fname:42s}  {w}x{h}  {size_kb:4d} KB')


def main():
    base = 'http://localhost:8080/blogs'

    print('[mocks: IDE]')
    shoot(f'file:///{MOCKS}/eclipse_newproject.html'.replace("\\", "/"),
          'mock-eclipse-newproject.png', w=1100, h=820)
    shoot(f'file:///{MOCKS}/eclipse.html'.replace("\\", "/"),
          'mock-eclipse-ide.png', w=1500, h=900)

    print('[mocks: pgAdmin]')
    shoot(f'file:///{MOCKS}/pgadmin_query.html'.replace("\\", "/"),
          'mock-pgadmin-init.png', w=1500, h=860)
    shoot(f'file:///{MOCKS}/pgadmin_authors.html'.replace("\\", "/"),
          'mock-pgadmin-authors.png', w=1500, h=720)
    shoot(f'file:///{MOCKS}/pgadmin_blogs.html'.replace("\\", "/"),
          'mock-pgadmin-blogs.png', w=1600, h=1100)

    print('[mocks: ER]')
    shoot(f'file:///{MOCKS}/er_diagram.html'.replace("\\", "/"),
          'mock-er-diagram.png', w=1280, h=620)

    print('[mocks: Git]')
    shoot(f'file:///{MOCKS}/git_history.html'.replace("\\", "/"),
          'mock-git-history.png', w=1280, h=1100)

    print('[live: Aurora Blogs]')
    shoot(f'{base}/',                       'site-01-index.png',         h=1100)
    shoot(f'{base}/author',                 'site-02-authors-list.png',  h=1100)
    shoot(f'{base}/author?action=edit&id=1','site-03-authors-edit.png',  h=1100)
    shoot(f'{base}/blog',                   'site-04-blogs-list.png',    h=1800)
    shoot(f'{base}/blog?action=edit&id=1',  'site-05-blogs-edit.png',    h=1800)


if __name__ == '__main__':
    main()
