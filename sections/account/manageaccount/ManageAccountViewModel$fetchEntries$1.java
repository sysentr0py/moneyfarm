package com.moneyfarm.sections.account.manageaccount;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.manageaccount.ManageAccountViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ManageAccountViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.manageaccount.ManageAccountViewModel$fetchEntries$1", f = "ManageAccountViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ManageAccountViewModel$fetchEntries$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ManageAccountViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManageAccountViewModel$fetchEntries$1(ManageAccountViewModel manageAccountViewModel, Continuation<? super ManageAccountViewModel$fetchEntries$1> continuation) {
        super(2, continuation);
        this.this$0 = manageAccountViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ManageAccountViewModel$fetchEntries$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ManageAccountViewModel$fetchEntries$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        MutableLiveData mutableLiveData;
        UserEntity.Contacts contacts;
        UserEntity.Contacts contacts2;
        UserEntity.PersonalDetails personalDetails;
        UserEntity.PersonalDetails personalDetails2;
        UserEntity.PersonalDetails personalDetails3;
        UserEntity.PersonalDetails personalDetails4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = userDataSource.getUser(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
        mutableLiveData = this.this$0.mEntriesLiveData;
        ManageAccountViewModel.Entry[] entryArr = new ManageAccountViewModel.Entry[6];
        String str = null;
        entryArr[0] = new ManageAccountViewModel.Entry.FirstName((userEntity == null || (personalDetails4 = userEntity.getPersonalDetails()) == null) ? null : personalDetails4.getFirstName());
        entryArr[1] = new ManageAccountViewModel.Entry.MiddleName((userEntity == null || (personalDetails3 = userEntity.getPersonalDetails()) == null) ? null : personalDetails3.getMiddleName());
        entryArr[2] = new ManageAccountViewModel.Entry.LastName((userEntity == null || (personalDetails2 = userEntity.getPersonalDetails()) == null) ? null : personalDetails2.getLastName());
        entryArr[3] = new ManageAccountViewModel.Entry.BirthDate(MfStringUtils.INSTANCE.formatDateLongDayMonthYear((userEntity == null || (personalDetails = userEntity.getPersonalDetails()) == null) ? null : personalDetails.getDateOfBirth()));
        entryArr[4] = new ManageAccountViewModel.Entry.Email((userEntity == null || (contacts2 = userEntity.getContacts()) == null) ? null : contacts2.getEmail());
        if (userEntity != null && (contacts = userEntity.getContacts()) != null) {
            str = contacts.getPhoneNumber();
        }
        entryArr[5] = new ManageAccountViewModel.Entry.PhoneNumber(str);
        mutableLiveData.setValue(CollectionsKt.listOf((Object[]) entryArr));
        return Unit.INSTANCE;
    }
}
