import os, runpy, sys
def run_script(base_dir, script_name):
    root=os.path.realpath(os.path.join(base_dir,"runner"))
    os.makedirs(root,exist_ok=True)
    path=os.path.realpath(os.path.join(root,script_name))
    if not path.startswith(root+os.sep) or not path.endswith(".py"):
        raise ValueError("Only .py files inside app-private runner folder are allowed")
    if not os.path.isfile(path):
        raise FileNotFoundError(path)
    sys.path.insert(0,root)
    sys.argv=[path]
    runpy.run_path(path,run_name="__main__")
