package com.moneyfarm.sections.newproductintro.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranchDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceCostsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class LifeInsuranceCostsViewModel$uiModelFlow$1 extends AdaptedFunctionReference implements Function4<LifeInsuranceBranch, LifeInsuranceLine.MultiBranch, Either<? extends MfErrorEntity, ? extends StaticFeesEntity>, Continuation<? super List<? extends LifeInsuranceBranchDetail.Section>>, Object>, SuspendFunction {
    /* JADX INFO: Access modifiers changed from: package-private */
    public LifeInsuranceCostsViewModel$uiModelFlow$1(Object obj) {
        super(4, obj, LifeInsuranceCostsViewModel.class, "computeUIModel", "computeUIModel(Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;Larrow/core/Either;)Ljava/util/List;", 4);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(LifeInsuranceBranch lifeInsuranceBranch, LifeInsuranceLine.MultiBranch multiBranch, Either<? extends MfErrorEntity, StaticFeesEntity> either, Continuation<? super List<? extends LifeInsuranceBranchDetail.Section>> continuation) {
        Object computeUIModel;
        computeUIModel = ((LifeInsuranceCostsViewModel) this.receiver).computeUIModel(lifeInsuranceBranch, multiBranch, either);
        return computeUIModel;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(LifeInsuranceBranch lifeInsuranceBranch, LifeInsuranceLine.MultiBranch multiBranch, Either<? extends MfErrorEntity, ? extends StaticFeesEntity> either, Continuation<? super List<? extends LifeInsuranceBranchDetail.Section>> continuation) {
        return invoke2(lifeInsuranceBranch, multiBranch, (Either<? extends MfErrorEntity, StaticFeesEntity>) either, continuation);
    }
}
