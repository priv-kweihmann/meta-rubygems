# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: yajl-ruby"
DESCRIPTION = "Ruby C bindings to the excellent Yajl JSON stream-based parser library."
HOMEPAGE = "https://github.com/brianmario/yajl-ruby"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=7dbd3a9f471247a243db5b62fe091587"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "026e7537b489e97cb9fc99e38c7718c6"
SRC_URI[sha256sum] = "d4e863c92245fb618c827666370245240f489ef56176de6b824c25134b75e373"

GEM_NAME = "yajl-ruby"

inherit rubygems
inherit rubygentest
inherit pkgconfig

INSANE_SKIP:${PN} += "rpaths"

BBCLASSEXTEND = "native"
