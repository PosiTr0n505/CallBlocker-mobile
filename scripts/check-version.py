import re
import subprocess
import sys

GRADLE_FILE = "app/build.gradle.kts"


def get_version(commit):
    content = subprocess.check_output(
        ["git", "show", f"{commit}:{GRADLE_FILE}"],
        text=True
    )

    code = re.search(r"versionCode\s*=\s*(\d+)", content)
    name = re.search(r'versionName\s*=\s*"([^"]+)"', content)

    if not code or not name:
        raise ValueError(f"Could not find versionCode/versionName in {GRADLE_FILE}")

    return int(code.group(1)), name.group(1)


def main():
    if len(sys.argv) != 3:
        print("Usage: check-version.py BASE_COMMIT HEAD_COMMIT")
        sys.exit(1)

    base, head = sys.argv[1], sys.argv[2]

    try:
        old_code, old_name = get_version(base)
        new_code, new_name = get_version(head)
    except (subprocess.CalledProcessError, ValueError) as error:
        print(f"Version check failed: {error}")
        sys.exit(1)

    errors = []

    if new_code <= old_code:
        errors.append(
            f"versionCode must increase: {old_code} -> {new_code}"
        )

    if new_name == old_name:
        errors.append(
            f"versionName must change: {old_name} -> {new_name}"
        )

    if errors:
        print("Version validation failed:")
        for error in errors:
            print(f"  - {error}")
        sys.exit(1)

    print(f"Version validation passed: {new_name} (code {new_code})")


if __name__ == "__main__":
    main()