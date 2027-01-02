# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: reek"
DESCRIPTION = "Reek is a tool that examines Ruby classes, modules and methods and reports any code smells it finds."
HOMEPAGE = "https://github.com/troessner/reek"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://License.txt;md5=59252b93b9ae85dab91487d72990f77c"

EXTRA_DEPENDS:append = " \
    rubygems-codeclimate-engine-rb \
"
EXTRA_RDEPENDS:append = " "

DEPENDS:class-native += "\
    rubygems-dry-schema-native \
    rubygems-logger-native \
    rubygems-rainbow-native \
    rubygems-rexml-native \
    rubygems-rubocop-ast-native \
"

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "4a2b738a69f5f1187592264661c1db64"
SRC_URI[sha256sum] = "16e9e339aae9b95c166a747683591bc7afcabe8e1724a77f4a775aa602b57f42"

GEM_NAME = "reek"

inherit rubygems
inherit rubygentest
inherit pkgconfig

RDEPENDS:${PN}:class-target += "\
    rubygems-dry-schema \
    rubygems-logger \
    rubygems-rainbow \
    rubygems-rexml \
    rubygems-rubocop-ast \
"

BBCLASSEXTEND = "native"
