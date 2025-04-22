Giải thích, phân tích câu hỏi, chọn đán án và giải thích chi tiết về lý do chọn trên từng đáp án sau. Từ đó đưa ra tips để nhớ dạng câu hỏi này khi làm bài thi OCP Java 11

Given the following contents of module-info.java,

module enthu.finance{
  exports com.enthu.Reports;
  requires enthu.utils;
}

Select correct statements.
Select 1 option(s):
Module name is finance.
com.enthu.Reports is the name of the class that this module exports.
This module depends on enthu.utils package.
This file must be present in enthu.finance directory if the source code is to be compiled using the --module-source-path option.
Other modules that depend on this module will be able to access com.enthu.Reports package as well as enthu.utils package.