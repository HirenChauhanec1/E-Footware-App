package com.codewithhiren.e_footwareapp.domain.use_case

import com.codewithhiren.e_footwareapp.domain.repo.FootRepo
import javax.inject.Inject


class GetDataUseCase @Inject constructor(private val footRepo: FootRepo) {

    operator fun invoke() = footRepo.getData()

}