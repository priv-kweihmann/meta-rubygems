# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: simplecov"
DESCRIPTION = "Code coverage for Ruby with a powerful configuration library and automatic merging of coverage across test suites"
HOMEPAGE = "https://github.com/simplecov-ruby/simplecov"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=52dad7570cca15719f73693673f6f53a"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-prism-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "43a436fa844ad0039b8fddb20ece7efe"
SRC_URI[sha256sum] = "117ba07643c5f3a26faa127ef622740c0f07c07c11c132d53fc9c26512376bf4"

GEM_NAME = "simplecov"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-prism \
"

BBCLASSEXTEND = "native"
