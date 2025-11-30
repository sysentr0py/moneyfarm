package com.moneyfarm.sections.portfolioapplication.lifeinsurance.questionnaire;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LifeInsuranceQuestionnaireIntroViewModel.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/questionnaire/LifeInsuranceQuestionnaireIntroViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "applicationId", "", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;)V", "createLifeInsurance", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceQuestionnaireIntroViewModel extends AbsLifeInsuranceStepViewModel {
    public static final String INVALID_PARAM_ERROR_SUFFIX = "invalid-parameters";
    private final String applicationId;
    private final LifeInsuranceRepository lifeInsuranceRepository;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceQuestionnaireIntroViewModel(String applicationId, LifeInsuranceRepository lifeInsuranceRepository) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        this.applicationId = applicationId;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
    }

    public final void createLifeInsurance() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceQuestionnaireIntroViewModel$createLifeInsurance$1(this, null), 3, null);
    }

    /* compiled from: LifeInsuranceQuestionnaireIntroViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0018\u0010\u0007\u001a\u00020\b*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/questionnaire/LifeInsuranceQuestionnaireIntroViewModel$Companion;", "", "<init>", "()V", "INVALID_PARAM_ERROR_SUFFIX", "", "getINVALID_PARAM_ERROR_SUFFIX$annotations", "isLifeInsuranceAlreadyCreatedError", "", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lcom/moneyfarm/domain/entities/error/MfErrorEntity;)Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getINVALID_PARAM_ERROR_SUFFIX$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isLifeInsuranceAlreadyCreatedError(MfErrorEntity mfErrorEntity) {
            String errorKey;
            return (mfErrorEntity instanceof MfErrorEntity.BadRequest) && (errorKey = ((MfErrorEntity.BadRequest) mfErrorEntity).getErrorKey()) != null && StringsKt.endsWith$default(errorKey, LifeInsuranceQuestionnaireIntroViewModel.INVALID_PARAM_ERROR_SUFFIX, false, 2, (Object) null);
        }
    }
}
