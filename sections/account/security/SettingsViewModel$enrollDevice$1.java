package com.moneyfarm.sections.account.security;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$enrollDevice$1", f = "SettingsViewModel.kt", i = {1, 1, 1, 1}, l = {169, 175}, m = "invokeSuspend", n = {"this_$iv", SentryBaseEvent.JsonKeys.USER, "$i$f$fold", "$i$a$-fold-SettingsViewModel$enrollDevice$1$2"}, s = {"L$0", "L$3", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$enrollDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $confirmedPassword;
    final /* synthetic */ Context $context;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$enrollDevice$1(String str, SettingsViewModel settingsViewModel, Context context, Continuation<? super SettingsViewModel$enrollDevice$1> continuation) {
        super(2, continuation);
        this.$confirmedPassword = str;
        this.this$0 = settingsViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$enrollDevice$1(this.$confirmedPassword, this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$enrollDevice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0052, code lost:
    
        if (r12 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ce A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:8:0x00a2, B:10:0x00bc, B:12:0x00c2, B:13:0x00c8, B:15:0x00ce, B:19:0x00de, B:21:0x00e2, B:24:0x00e5, B:26:0x00eb, B:30:0x00f3, B:37:0x0078), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e2 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:8:0x00a2, B:10:0x00bc, B:12:0x00c2, B:13:0x00c8, B:15:0x00ce, B:19:0x00de, B:21:0x00e2, B:24:0x00e5, B:26:0x00eb, B:30:0x00f3, B:37:0x0078), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00de A[EDGE_INSN: B:23:0x00de->B:19:0x00de BREAK  A[LOOP:0: B:13:0x00c8->B:22:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00eb A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:8:0x00a2, B:10:0x00bc, B:12:0x00c2, B:13:0x00c8, B:15:0x00ce, B:19:0x00de, B:21:0x00e2, B:24:0x00e5, B:26:0x00eb, B:30:0x00f3, B:37:0x0078), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f3 A[Catch: Exception -> 0x0024, TRY_LEAVE, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:8:0x00a2, B:10:0x00bc, B:12:0x00c2, B:13:0x00c8, B:15:0x00ce, B:19:0x00de, B:21:0x00e2, B:24:0x00e5, B:26:0x00eb, B:30:0x00f3, B:37:0x0078), top: B:2:0x0009 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.moneyfarm.sections.account.security.SettingsViewModel, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        SettingsViewModel settingsViewModel;
        LiveEvent liveEvent2;
        LiveEvent liveEvent3;
        Context context;
        Auth0Associate mAuth0Associate;
        String mRecoveryCode;
        LiveEvent liveEvent4;
        List<String> recoveryCodes;
        Iterator<T> it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        Object obj2 = null;
        try {
        } catch (Exception e) {
            liveEvent = ((SettingsViewModel) r1).mGuardianEnrollmentLiveData;
            liveEvent.setValue(new LiveDataResult.ErrorException(e));
        }
        if (r1 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$confirmedPassword.length() == 0) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            obj = this.this$0.getUserDataSource().getUser(this);
        } else {
            if (r1 != 1) {
                if (r1 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) this.L$2;
                settingsViewModel = (SettingsViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) obj;
                settingsViewModel.setMMfaToken((Pair) pair.getFirst());
                settingsViewModel.setMAuth0Associate((Auth0Associate) pair.getSecond());
                mAuth0Associate = settingsViewModel.getMAuth0Associate();
                if (mAuth0Associate != null && (recoveryCodes = mAuth0Associate.getRecoveryCodes()) != null) {
                    it = recoveryCodes.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!StringsKt.isBlank((String) next)) {
                            obj2 = next;
                            break;
                        }
                    }
                    str = (String) obj2;
                    if (str != null) {
                        settingsViewModel.mRecoveryCode = str;
                    }
                }
                mRecoveryCode = settingsViewModel.getMRecoveryCode();
                if (mRecoveryCode == null) {
                    liveEvent4 = settingsViewModel.mRecoveryLiveEvent;
                    liveEvent4.postValue(mRecoveryCode);
                } else {
                    settingsViewModel.continueDeviceEnrolling(context);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        settingsViewModel = this.this$0;
        String str2 = this.$confirmedPassword;
        Context context2 = this.$context;
        if (either instanceof Either.Right) {
            UserEntity userEntity = (UserEntity) ((Either.Right) either).getValue();
            liveEvent3 = settingsViewModel.mGuardianEnrollmentLiveData;
            liveEvent3.setValue(new LiveDataResult.Loading(false, null, 3, null));
            Datamanager dataManager = settingsViewModel.getDataManager();
            String email = userEntity.getContacts().getEmail();
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = settingsViewModel;
            this.L$2 = context2;
            this.L$3 = SpillingKt.nullOutSpilledVariable(userEntity);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 2;
            obj = dataManager.getMFAEnrollmentQRCode(email, str2, this);
            if (obj != coroutine_suspended) {
                context = context2;
                Pair pair2 = (Pair) obj;
                settingsViewModel.setMMfaToken((Pair) pair2.getFirst());
                settingsViewModel.setMAuth0Associate((Auth0Associate) pair2.getSecond());
                mAuth0Associate = settingsViewModel.getMAuth0Associate();
                if (mAuth0Associate != null) {
                    it = recoveryCodes.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    str = (String) obj2;
                    if (str != null) {
                    }
                }
                mRecoveryCode = settingsViewModel.getMRecoveryCode();
                if (mRecoveryCode == null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (either instanceof Either.Left) {
            liveEvent2 = settingsViewModel.mAssociateSMSLiveEvent;
            liveEvent2.setValue(new LiveDataResult.ErrorException(new IllegalArgumentException("User cannot be null!")));
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
