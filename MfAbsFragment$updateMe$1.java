package com.moneyfarm;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfAbsFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.MfAbsFragment$updateMe$1", f = "MfAbsFragment.kt", i = {0}, l = {246}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class MfAbsFragment$updateMe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<MfErrorEntity, Unit> $onError;
    final /* synthetic */ Function1<UserEntity, Unit> $onSuccess;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MfAbsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MfAbsFragment$updateMe$1(MfAbsFragment mfAbsFragment, Function1<? super MfErrorEntity, Unit> function1, Function1<? super UserEntity, Unit> function12, Continuation<? super MfAbsFragment$updateMe$1> continuation) {
        super(2, continuation);
        this.this$0 = mfAbsFragment;
        this.$onError = function1;
        this.$onSuccess = function12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MfAbsFragment$updateMe$1 mfAbsFragment$updateMe$1 = new MfAbsFragment$updateMe$1(this.this$0, this.$onError, this.$onSuccess, continuation);
        mfAbsFragment$updateMe$1.L$0 = obj;
        return mfAbsFragment$updateMe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MfAbsFragment$updateMe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        UserDataSource userDataSource2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.getUserDataSource();
            userDataSource.clearAll();
            userDataSource2 = this.this$0.getUserDataSource();
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = userDataSource2.getUser(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        Function1<MfErrorEntity, Unit> function1 = this.$onError;
        final MfAbsFragment mfAbsFragment = this.this$0;
        final Function1<UserEntity, Unit> function12 = this.$onSuccess;
        if (either instanceof Either.Right) {
            final UserEntity userEntity = (UserEntity) ((Either.Right) either).getValue();
            FeatureProviders.INSTANCE.setUser(userEntity, new Function0() { // from class: com.moneyfarm.MfAbsFragment$updateMe$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$3$lambda$2;
                    invokeSuspend$lambda$3$lambda$2 = MfAbsFragment$updateMe$1.invokeSuspend$lambda$3$lambda$2(UserEntity.this, mfAbsFragment, function12);
                    return invokeSuspend$lambda$3$lambda$2;
                }
            });
        } else {
            if (!(either instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            if (function1 != null) {
                function1.invoke(mfErrorEntity);
            } else {
                mfAbsFragment.setLoading(false);
                MfAlertUtils.INSTANCE.showError(mfAbsFragment.getActivity(), mfErrorEntity);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3$lambda$2(UserEntity userEntity, MfAbsFragment mfAbsFragment, Function1 function1) {
        Datamanager datamanager;
        Trackers.INSTANCE.trackUser(userEntity, false);
        datamanager = mfAbsFragment.getDatamanager();
        datamanager.initializePlatform(userEntity.getPlatform());
        mfAbsFragment.setLoading(false);
        function1.invoke(userEntity);
        return Unit.INSTANCE;
    }
}
