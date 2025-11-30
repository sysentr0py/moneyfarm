package com.moneyfarm.sections.account.security;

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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$enrollSMS$1", f = "SettingsViewModel.kt", i = {1, 1, 1, 1}, l = {215, 221}, m = "invokeSuspend", n = {"this_$iv", SentryBaseEvent.JsonKeys.USER, "$i$f$fold", "$i$a$-fold-SettingsViewModel$enrollSMS$1$2"}, s = {"L$0", "L$2", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$enrollSMS$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $confirmedPassword;
    final /* synthetic */ String $phoneNumber;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$enrollSMS$1(String str, SettingsViewModel settingsViewModel, String str2, Continuation<? super SettingsViewModel$enrollSMS$1> continuation) {
        super(2, continuation);
        this.$confirmedPassword = str;
        this.this$0 = settingsViewModel;
        this.$phoneNumber = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$enrollSMS$1(this.$confirmedPassword, this.this$0, this.$phoneNumber, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$enrollSMS$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x004f, code lost:
    
        if (r12 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8 A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:7:0x001c, B:8:0x009c, B:10:0x00b6, B:12:0x00bc, B:13:0x00c2, B:15:0x00c8, B:19:0x00d8, B:21:0x00dc, B:24:0x00df), top: B:6:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00dc A[Catch: Exception -> 0x0021, TryCatch #1 {Exception -> 0x0021, blocks: (B:7:0x001c, B:8:0x009c, B:10:0x00b6, B:12:0x00bc, B:13:0x00c2, B:15:0x00c8, B:19:0x00d8, B:21:0x00dc, B:24:0x00df), top: B:6:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d8 A[EDGE_INSN: B:23:0x00d8->B:19:0x00d8 BREAK  A[LOOP:0: B:13:0x00c2->B:22:?], SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        LiveEvent liveEvent2;
        SettingsViewModel settingsViewModel;
        LiveEvent liveEvent3;
        Auth0Associate mAuth0Associate;
        LiveEvent liveEvent4;
        List<String> recoveryCodes;
        Iterator<T> it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$confirmedPassword.length() == 0) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            obj = this.this$0.getUserDataSource().getUser(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                settingsViewModel = (SettingsViewModel) this.L$1;
                try {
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
                    liveEvent4 = settingsViewModel.mAssociateSMSLiveEvent;
                    liveEvent4.postValue(new LiveDataResult.Success(Boxing.boxBoolean(false)));
                } catch (Exception e) {
                    e = e;
                    liveEvent3 = settingsViewModel.mAssociateSMSLiveEvent;
                    liveEvent3.setValue(new LiveDataResult.ErrorException(e));
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        SettingsViewModel settingsViewModel2 = this.this$0;
        String str2 = this.$confirmedPassword;
        String str3 = this.$phoneNumber;
        if (either instanceof Either.Right) {
            UserEntity userEntity = (UserEntity) ((Either.Right) either).getValue();
            liveEvent2 = settingsViewModel2.mAssociateSMSLiveEvent;
            liveEvent2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            try {
                Datamanager dataManager = settingsViewModel2.getDataManager();
                String email = userEntity.getContacts().getEmail();
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = settingsViewModel2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(userEntity);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 2;
                obj = dataManager.getMFAEnrollmentSMS(email, str2, str3, this);
            } catch (Exception e2) {
                e = e2;
                settingsViewModel = settingsViewModel2;
                liveEvent3 = settingsViewModel.mAssociateSMSLiveEvent;
                liveEvent3.setValue(new LiveDataResult.ErrorException(e));
                return Unit.INSTANCE;
            }
            if (obj != coroutine_suspended) {
                settingsViewModel = settingsViewModel2;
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
                liveEvent4 = settingsViewModel.mAssociateSMSLiveEvent;
                liveEvent4.postValue(new LiveDataResult.Success(Boxing.boxBoolean(false)));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (either instanceof Either.Left) {
            liveEvent = settingsViewModel2.mAssociateSMSLiveEvent;
            liveEvent.setValue(new LiveDataResult.ErrorException(new IllegalArgumentException("User cannot be null!")));
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
