package com.moneyfarm.sections.contacts.consultant;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.MockMviViewModel;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConsultantCard.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ConsultantCardKt {
    public static final ComposableSingletons$ConsultantCardKt INSTANCE = new ComposableSingletons$ConsultantCardKt();

    /* renamed from: lambda$-1194169760, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f504lambda$1194169760 = ComposableLambdaKt.composableLambdaInstance(-1194169760, false, new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1194169760$lambda$0;
            lambda__1194169760$lambda$0 = ComposableSingletons$ConsultantCardKt.lambda__1194169760$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1194169760$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1716589285 = ComposableLambdaKt.composableLambdaInstance(1716589285, false, new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1716589285$lambda$1;
            lambda_1716589285$lambda$1 = ComposableSingletons$ConsultantCardKt.lambda_1716589285$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1716589285$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1519081572 = ComposableLambdaKt.composableLambdaInstance(1519081572, false, new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1519081572$lambda$2;
            lambda_1519081572$lambda$2 = ComposableSingletons$ConsultantCardKt.lambda_1519081572$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1519081572$lambda$2;
        }
    });

    /* renamed from: lambda$-1203830043, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f505lambda$1203830043 = ComposableLambdaKt.composableLambdaInstance(-1203830043, false, new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1203830043$lambda$3;
            lambda__1203830043$lambda$3 = ComposableSingletons$ConsultantCardKt.lambda__1203830043$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1203830043$lambda$3;
        }
    });

    /* renamed from: lambda$-1953694158, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f506lambda$1953694158 = ComposableLambdaKt.composableLambdaInstance(-1953694158, false, new Function2() { // from class: com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1953694158$lambda$4;
            lambda__1953694158$lambda$4 = ComposableSingletons$ConsultantCardKt.lambda__1953694158$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1953694158$lambda$4;
        }
    });

    /* renamed from: getLambda$-1194169760$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18521getLambda$1194169760$app_playStoreRelease() {
        return f504lambda$1194169760;
    }

    /* renamed from: getLambda$-1203830043$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18522getLambda$1203830043$app_playStoreRelease() {
        return f505lambda$1203830043;
    }

    /* renamed from: getLambda$-1953694158$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18523getLambda$1953694158$app_playStoreRelease() {
        return f506lambda$1953694158;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1519081572$app_playStoreRelease() {
        return lambda$1519081572;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1716589285$app_playStoreRelease() {
        return lambda$1716589285;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1194169760$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C200@8343L215:ConsultantCard.kt#ykkbaz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1194169760, i, -1, "com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt.lambda$-1194169760.<anonymous> (ConsultantCard.kt:200)");
            }
            ConsultantCardKt.ConsultantCard(PackageType.Core, null, new MockMviViewModel(ConsultantCard.State.Loading.INSTANCE), null, composer, 3078, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1716589285$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C215@8720L226:ConsultantCard.kt#ykkbaz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716589285, i, -1, "com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt.lambda$1716589285.<anonymous> (ConsultantCard.kt:215)");
            }
            ConsultantCardKt.ConsultantCard(PackageType.Core, null, new MockMviViewModel(ConsultantCard.State.AwaitingAssignment.INSTANCE), null, composer, 3078, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1519081572$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C230@9105L673:ConsultantCard.kt#ykkbaz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1519081572, i, -1, "com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt.lambda$1519081572.<anonymous> (ConsultantCard.kt:230)");
            }
            PackageType packageType = PackageType.Core;
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            ConsultantCardKt.ConsultantCard(packageType, null, new MockMviViewModel(new ConsultantCard.State.ConsultantAssigned(new ConsultantEntity(uuid, "Andrea", "Rocchetti", "Investment advisor", "+44 428092 48302", "some@email.nu", "bookingUrl"))), null, composer, 3078, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1203830043$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C255@9936L219:ConsultantCard.kt#ykkbaz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1203830043, i, -1, "com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt.lambda$-1203830043.<anonymous> (ConsultantCard.kt:255)");
            }
            ConsultantCardKt.ConsultantCard(PackageType.Core, null, new MockMviViewModel(ConsultantCard.State.UpsellNoCta.INSTANCE), null, composer, 3078, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1953694158$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C270@10318L214:ConsultantCard.kt#ykkbaz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1953694158, i, -1, "com.moneyfarm.sections.contacts.consultant.ComposableSingletons$ConsultantCardKt.lambda$-1953694158.<anonymous> (ConsultantCard.kt:270)");
            }
            ConsultantCardKt.ConsultantCard(PackageType.Core, null, new MockMviViewModel(ConsultantCard.State.Upsell.INSTANCE), null, composer, 3078, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
