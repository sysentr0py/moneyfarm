package com.moneyfarm.sections.mfa;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.mfa.MFAMethodsViewModel;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MFAMethodsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.mfa.MFAMethodsViewModel$setupAuthenticators$1", f = "MFAMethodsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class MFAMethodsViewModel$setupAuthenticators$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Auth0Authenticator $currentAuthenticator;
    final /* synthetic */ List<Auth0Authenticator> $mfaAuthenticators;
    int label;
    final /* synthetic */ MFAMethodsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFAMethodsViewModel$setupAuthenticators$1(MFAMethodsViewModel mFAMethodsViewModel, List<Auth0Authenticator> list, Auth0Authenticator auth0Authenticator, Continuation<? super MFAMethodsViewModel$setupAuthenticators$1> continuation) {
        super(2, continuation);
        this.this$0 = mFAMethodsViewModel;
        this.$mfaAuthenticators = list;
        this.$currentAuthenticator = auth0Authenticator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFAMethodsViewModel$setupAuthenticators$1(this.this$0, this.$mfaAuthenticators, this.$currentAuthenticator, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MFAMethodsViewModel$setupAuthenticators$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Auth0Authenticator.Type type;
        Auth0Authenticator.OOBChannel oOBChannel;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                mutableLiveData2 = this.this$0.mEntriesLiveData;
                List<Auth0Authenticator> list = this.$mfaAuthenticators;
                Auth0Authenticator auth0Authenticator = this.$currentAuthenticator;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    Auth0Authenticator auth0Authenticator2 = (Auth0Authenticator) obj2;
                    if (!Intrinsics.areEqual(auth0Authenticator != null ? auth0Authenticator.getId() : null, auth0Authenticator2.getId()) && auth0Authenticator2.getActive()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (MFAMethodsViewModel.MFAMethod mFAMethod : MFAMethodsViewModel.MFAMethod.INSTANCE.values()) {
                    if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.OTP) {
                        type = Auth0Authenticator.Type.OTP;
                        oOBChannel = Auth0Authenticator.OOBChannel.Undefined;
                    } else if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.Push) {
                        type = Auth0Authenticator.Type.OOB;
                        oOBChannel = Auth0Authenticator.OOBChannel.Push;
                    } else if (mFAMethod instanceof MFAMethodsViewModel.MFAMethod.RecoveryCode) {
                        type = Auth0Authenticator.Type.RecoveryCode;
                        oOBChannel = Auth0Authenticator.OOBChannel.Undefined;
                    } else {
                        if (!(mFAMethod instanceof MFAMethodsViewModel.MFAMethod.SMS)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        type = Auth0Authenticator.Type.OOB;
                        oOBChannel = Auth0Authenticator.OOBChannel.SMS;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        Auth0Authenticator auth0Authenticator3 = (Auth0Authenticator) obj3;
                        if (auth0Authenticator3.getType() == type && auth0Authenticator3.getOobChannel() == oOBChannel) {
                            arrayList4.add(obj3);
                        }
                    }
                    List sortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.moneyfarm.sections.mfa.MFAMethodsViewModel$setupAuthenticators$1$invokeSuspend$lambda$6$lambda$5$lambda$4$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(((Auth0Authenticator) t).getName(), ((Auth0Authenticator) t2).getName());
                        }
                    });
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(sortedWith, 10));
                    Iterator it = sortedWith.iterator();
                    while (it.hasNext()) {
                        arrayList5.add(new MFAMethodsViewModel.MethodData((Auth0Authenticator) it.next(), mFAMethod));
                    }
                    arrayList3.addAll(arrayList5);
                }
                mutableLiveData2.setValue(new LiveDataResult.Success(arrayList3));
            } catch (Exception e) {
                mutableLiveData = this.this$0.mEntriesLiveData;
                mutableLiveData.setValue(new LiveDataResult.ErrorException(e));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
