fix_argon2_metadata() {
    if [ -f "${S}/pyproject.toml" ]; then
        echo ">>> Patching argon2-cffi pyproject metadata for Yocto"

        # Drop unsupported Python classifiers that old hatchling doesn't know
        sed -i '/Programming Language :: Python :: 3\.13/d' "${S}/pyproject.toml" || true
        sed -i '/Programming Language :: Python :: 3\.14/d' "${S}/pyproject.toml" || true

        # Drop license-files array; old hatchling wants a table here and crashes otherwise
        sed -i '/license-files *=/d' "${S}/pyproject.toml" || true
    fi
}

do_compile:prepend() {
    fix_argon2_metadata
}
