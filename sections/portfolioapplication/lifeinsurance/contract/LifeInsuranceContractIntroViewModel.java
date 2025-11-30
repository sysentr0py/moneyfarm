package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.legacy.Document;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.isNotAttached;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LifeInsuranceContractIntroViewModel.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0082@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractIntroViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "isBrokerageMandateSigned", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyConsent", "", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractIntroViewModel extends AbsLifeInsuranceStepViewModel {
    private final Datamanager datamanager;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final Trackers trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceContractIntroViewModel(LifeInsuranceRepository lifeInsuranceRepository, Datamanager datamanager, Trackers trackers) {
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.datamanager = datamanager;
        this.trackers = trackers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[Catch: Exception -> 0x002a, TryCatch #0 {Exception -> 0x002a, blocks: (B:10:0x0026, B:11:0x0042, B:13:0x0048, B:14:0x004e, B:16:0x0054, B:18:0x005d, B:19:0x0063, B:23:0x0076, B:29:0x007c, B:37:0x0037), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isBrokerageMandateSigned(Continuation<? super Either<? extends MfErrorEntity, Boolean>> continuation) {
        LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1 lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1;
        int i;
        List list;
        Object obj;
        try {
            if (continuation instanceof LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1) {
                lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1 = (LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1) continuation;
                if ((lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.label & Integer.MIN_VALUE) != 0) {
                    lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.label -= Integer.MIN_VALUE;
                    Object obj2 = lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.label;
                    boolean z = true;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        Datamanager datamanager = this.datamanager;
                        lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.label = 1;
                        obj2 = datamanager.getLegacyDocuments(lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    list = (List) obj2;
                    obj = null;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            Document document = (Document) next;
                            if (Intrinsics.areEqual(document != null ? document.getUserFullName() : null, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14189xe72e5f30(), new MfSParam[0]))) {
                                obj = next;
                                break;
                            }
                        }
                        obj = (Document) obj;
                    }
                    if (obj != null) {
                        z = false;
                    }
                    return EitherKt.right(Boxing.boxBoolean(z));
                }
            }
            if (i != 0) {
            }
            list = (List) obj2;
            obj = null;
            if (list != null) {
            }
            if (obj != null) {
            }
            return EitherKt.right(Boxing.boxBoolean(z));
        } catch (Exception e) {
            return new Either.Left(new MfErrorEntity.Undefined(e));
        }
        lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1 = new LifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1(this, continuation);
        Object obj22 = lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = lifeInsuranceContractIntroViewModel$isBrokerageMandateSigned$1.label;
        boolean z2 = true;
    }

    public final void verifyConsent(String lifeInsuranceId) {
        Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceContractIntroViewModel$verifyConsent$1(this, null), 3, null);
    }

    /* compiled from: LifeInsuranceContractIntroViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\u0005*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractIntroViewModel$Companion;", "", "<init>", "()V", "preRequiredConsentGranted", "", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "getPreRequiredConsentGranted", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;)Z", "contractConsentGranted", "getContractConsentGranted", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getPreRequiredConsentGranted(LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity) {
            return lifeInsuranceLegalRequirementsEntity.getDigitalSellingAgreement() && lifeInsuranceLegalRequirementsEntity.getDocumentationTransmissionAgreement();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getContractConsentGranted(LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity) {
            return lifeInsuranceLegalRequirementsEntity.getBiometricDataUsageAgreement() && lifeInsuranceLegalRequirementsEntity.getTermsAndConditionsAgreement();
        }
    }
}
