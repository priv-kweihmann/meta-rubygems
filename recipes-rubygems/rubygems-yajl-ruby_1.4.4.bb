# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: yajl-ruby"
DESCRIPTION = "Ruby C bindings to the excellent Yajl JSON stream-based parser library."
HOMEPAGE = "https://github.com/brianmario/yajl-ruby"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7dbd3a9f471247a243db5b62fe091587"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "fb31750fd326d15abca62ed567d501f0"
SRC_URI[sha256sum] = "d7d8f5a3d7f044fcd29a61b41f58aa44ab127ab357e572dace54ea4ea6a2f1c3"

GEM_NAME = "yajl-ruby"

inherit rubygems
inherit rubygentest
inherit pkgconfig

INSANE_SKIP:${PN} += "rpaths"

BBCLASSEXTEND = "native"
