# SPDX-License-Identifier: MIT
SUMMARY = "RubyGem: diff-lcs"
DESCRIPTION = "Diff::LCS computes the difference between two Enumerable sequences using theMcIlroy-Hunt longest common subsequence (LCS) algorithm"
HOMEPAGE = "https://github.com/halostatue/diff-lcs"

LICENSE = "MIT AND Artistic-2.0 AND GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://LICENCE.md;md5=33d75b53de542603d3cbc8a4b5bea58b"

EXTRA_DEPENDS:append = " "
EXTRA_RDEPENDS:append = " "

GEM_INSTALL_FLAGS:append = " "

SRC_URI[md5sum] = "26664a2312f91a8bd3e198a1126fc8f7"
SRC_URI[sha256sum] = "dbb79800bf020b1c864a045e12fae8901b4986559f4078b79fe0541975506a7a"

GEM_NAME = "diff-lcs"

inherit rubygems
inherit rubygentest
inherit pkgconfig

BBCLASSEXTEND = "native"
