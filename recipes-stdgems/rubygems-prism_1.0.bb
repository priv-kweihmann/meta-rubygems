# SPDX-License-Identifier: MIT
SUMMARY = "Meta package for prism"
DESCRIPTION = "Prism is a portable, error tolerant, and maintainable recursive descent parser for the Ruby language"

LICENSE = "Ruby"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Ruby;md5=105fc57d3f4d3122db32912f3e6107d0"

do_configure[noexec] = True
do_compile[noexec] = True
do_install[noexec] = True

PACKAGES = "${PN}"

RDEPENDS:${PN} = "ruby"
ALLOW_EMPTY:${PN} = "1"
FILES:${PN} = ""

BBCLASSEXTEND = "native"
