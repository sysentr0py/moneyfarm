package com.moneyfarm.core.interactors.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceApplicationBreadcrumbsUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\b2\u0006\u0010\n\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase$Input;", "", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Input", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LifeInsuranceApplicationBreadcrumbsUseCase implements UseCase<Input, List<? extends PortfolioApplicationRow.Breadcrumb>> {
    public static final int $stable = 0;

    /* compiled from: LifeInsuranceApplicationBreadcrumbsUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioApplicationRow.Breadcrumb.State.values().length];
            try {
                iArr[PortfolioApplicationRow.Breadcrumb.State.Todo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioApplicationRow.Breadcrumb.State.Progress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioApplicationRow.Breadcrumb.State.Done.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(Input input, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioApplicationRow.Breadcrumb>>> continuation) {
        return execute2(input, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(Input input, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationRow.Breadcrumb>>> continuation) {
        List listOf;
        LifeInsuranceEntity.Status status = input.getStatus();
        if (status == null) {
            status = LifeInsuranceEntity.Status.Draft;
        }
        LifeInsuranceEntity.Status status2 = status;
        if (status2.compareTo(LifeInsuranceEntity.Status.PaymentCreated) >= 0) {
            listOf = CollectionsKt.emptyList();
        } else {
            listOf = CollectionsKt.listOf((Object[]) new PortfolioApplicationRow.Breadcrumb[]{execute$buildBreadcrumb(status2, input, MfSSmithersKey.INSTANCE.m14154getLifeInsuranceBreadcrumbsQuestionnaireTitleJxLJQgU(), null, LifeInsuranceEntity.Status.Draft, LifeInsuranceEntity.Status.ApplicationDraft), execute$buildBreadcrumb(status2, input, MfSSmithersKey.INSTANCE.m14153getLifeInsuranceBreadcrumbsProposalTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14152getLifeInsuranceBreadcrumbsProposalMarkdownJxLJQgU(), LifeInsuranceEntity.Status.ApplicationDraft, LifeInsuranceEntity.Status.ApplicationReadyToSign), execute$buildBreadcrumb(status2, input, MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14150getLifeInsuranceBreadcrumbsContractMarkdownJxLJQgU(), LifeInsuranceEntity.Status.ApplicationReadyToSign, LifeInsuranceEntity.Status.ApplicationSigned), execute$buildBreadcrumb(status2, input, MfSSmithersKey.INSTANCE.m14149getLifeInsuranceBreadcrumbsAddFundsTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14148getLifeInsuranceBreadcrumbsAddFundsMarkdownJxLJQgU(), LifeInsuranceEntity.Status.ApplicationSigned, null)});
        }
        return EitherKt.right(listOf);
    }

    private static final PortfolioApplicationRow.Breadcrumb execute$buildBreadcrumb(LifeInsuranceEntity.Status status, final Input input, final String str, final String str2, LifeInsuranceEntity.Status status2, LifeInsuranceEntity.Status status3) {
        PortfolioApplicationRow.Breadcrumb.State state;
        Function0<Unit> function0;
        if (status3 != null && status.compareTo(status3) >= 0) {
            state = PortfolioApplicationRow.Breadcrumb.State.Done;
        } else {
            state = status.compareTo(status2) >= 0 ? PortfolioApplicationRow.Breadcrumb.State.Progress : PortfolioApplicationRow.Breadcrumb.State.Todo;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            if (str2 != null) {
                function0 = new Function0() { // from class: com.moneyfarm.core.interactors.lifeinsurance.LifeInsuranceApplicationBreadcrumbsUseCase$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit execute$buildBreadcrumb$lambda$1$lambda$0;
                        execute$buildBreadcrumb$lambda$1$lambda$0 = LifeInsuranceApplicationBreadcrumbsUseCase.execute$buildBreadcrumb$lambda$1$lambda$0(LifeInsuranceApplicationBreadcrumbsUseCase.Input.this, str, str2);
                        return execute$buildBreadcrumb$lambda$1$lambda$0;
                    }
                };
                return new PortfolioApplicationRow.Breadcrumb(str, null, state, function0);
            }
            function0 = null;
            return new PortfolioApplicationRow.Breadcrumb(str, null, state, function0);
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            function0 = null;
            return new PortfolioApplicationRow.Breadcrumb(str, null, state, function0);
        }
        function0 = input.getOpenPortfolioApplication();
        return new PortfolioApplicationRow.Breadcrumb(str, null, state, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$buildBreadcrumb$lambda$1$lambda$0(Input input, String str, String str2) {
        input.getOnShowTodoBottomSheet().invoke(isNotAttached.m4toTextrcJrKQc(str, new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(str2, new MfSParam[0]));
        return Unit.INSTANCE;
    }

    /* compiled from: LifeInsuranceApplicationBreadcrumbsUseCase.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0003J_\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u000328\b\u0002\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011RA\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/moneyfarm/core/interactors/lifeinsurance/LifeInsuranceApplicationBreadcrumbsUseCase$Input;", "", "status", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "onShowTodoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "", "openPortfolioApplication", "Lkotlin/Function0;", "<init>", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "getStatus", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "getOnShowTodoBottomSheet", "()Lkotlin/jvm/functions/Function2;", "getOpenPortfolioApplication", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Input {
        public static final int $stable = 0;
        private final Function2<String, String, Unit> onShowTodoBottomSheet;
        private final Function0<Unit> openPortfolioApplication;
        private final LifeInsuranceEntity.Status status;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Input copy$default(Input input, LifeInsuranceEntity.Status status, Function2 function2, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                status = input.status;
            }
            if ((i & 2) != 0) {
                function2 = input.onShowTodoBottomSheet;
            }
            if ((i & 4) != 0) {
                function0 = input.openPortfolioApplication;
            }
            return input.copy(status, function2, function0);
        }

        /* renamed from: component1, reason: from getter */
        public final LifeInsuranceEntity.Status getStatus() {
            return this.status;
        }

        public final Function2<String, String, Unit> component2() {
            return this.onShowTodoBottomSheet;
        }

        public final Function0<Unit> component3() {
            return this.openPortfolioApplication;
        }

        public final Input copy(LifeInsuranceEntity.Status status, Function2<? super String, ? super String, Unit> onShowTodoBottomSheet, Function0<Unit> openPortfolioApplication) {
            Intrinsics.checkNotNullParameter(onShowTodoBottomSheet, "onShowTodoBottomSheet");
            Intrinsics.checkNotNullParameter(openPortfolioApplication, "openPortfolioApplication");
            return new Input(status, onShowTodoBottomSheet, openPortfolioApplication);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return this.status == input.status && Intrinsics.areEqual(this.onShowTodoBottomSheet, input.onShowTodoBottomSheet) && Intrinsics.areEqual(this.openPortfolioApplication, input.openPortfolioApplication);
        }

        public int hashCode() {
            LifeInsuranceEntity.Status status = this.status;
            return ((((status == null ? 0 : status.hashCode()) * 31) + this.onShowTodoBottomSheet.hashCode()) * 31) + this.openPortfolioApplication.hashCode();
        }

        public String toString() {
            return "Input(status=" + this.status + ", onShowTodoBottomSheet=" + this.onShowTodoBottomSheet + ", openPortfolioApplication=" + this.openPortfolioApplication + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Input(LifeInsuranceEntity.Status status, Function2<? super String, ? super String, Unit> onShowTodoBottomSheet, Function0<Unit> openPortfolioApplication) {
            Intrinsics.checkNotNullParameter(onShowTodoBottomSheet, "onShowTodoBottomSheet");
            Intrinsics.checkNotNullParameter(openPortfolioApplication, "openPortfolioApplication");
            this.status = status;
            this.onShowTodoBottomSheet = onShowTodoBottomSheet;
            this.openPortfolioApplication = openPortfolioApplication;
        }

        public final Function2<String, String, Unit> getOnShowTodoBottomSheet() {
            return this.onShowTodoBottomSheet;
        }

        public final Function0<Unit> getOpenPortfolioApplication() {
            return this.openPortfolioApplication;
        }

        public final LifeInsuranceEntity.Status getStatus() {
            return this.status;
        }
    }
}
