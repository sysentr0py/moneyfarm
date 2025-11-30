package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.sections.account.pension.PensionInboxIntent;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u0015H\u0002J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/account/pension/PensionInboxViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "pensionInboxRepository", "Lcom/moneyfarm/domain/repository/PensionInboxRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/repository/PensionInboxRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "Lcom/moneyfarm/sections/account/pension/NavigationDirection;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "conversations", "", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "messages", "Lcom/moneyfarm/domain/entities/pension/PensionConversationMessageEntity;", "userInitials", "", "onIntent", "", "intent", "Lcom/moneyfarm/sections/account/pension/PensionInboxIntent;", "getConversations", "getMessages", "conversation", "sendNewMessage", "message", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionInboxViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Pair<PensionInboxState, NavigationDirection>> _state;
    private List<PensionConversationEntity> conversations;
    private List<PensionConversationMessageEntity> messages;
    private final PensionInboxRepository pensionInboxRepository;
    private final StateFlow<Pair<PensionInboxState, NavigationDirection>> state;
    private final UserDataSource userDataSource;
    private String userInitials;

    public PensionInboxViewModel(SavedStateHandle savedStateHandle, PensionInboxRepository pensionInboxRepository, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(pensionInboxRepository, "pensionInboxRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.pensionInboxRepository = pensionInboxRepository;
        this.userDataSource = userDataSource;
        MutableStateFlow<Pair<PensionInboxState, NavigationDirection>> MutableStateFlow = StateFlowKt.MutableStateFlow(TuplesKt.to(PensionInboxState.Loading.INSTANCE, NavigationDirection.Fade));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        this.conversations = CollectionsKt.emptyList();
        this.messages = CollectionsKt.emptyList();
        this.userInitials = "";
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final StateFlow<Pair<PensionInboxState, NavigationDirection>> getState() {
        return this.state;
    }

    /* compiled from: PensionInboxViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$1", f = "PensionInboxViewModel.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.account.pension.PensionInboxViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            UserEntity.PersonalDetails personalDetails;
            String lastName;
            Object firstOrNull;
            UserEntity.PersonalDetails personalDetails2;
            String firstName;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PensionInboxViewModel.this.getConversations();
                this.label = 1;
                obj = PensionInboxViewModel.this.userDataSource.getUser(this);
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
            PensionInboxViewModel pensionInboxViewModel = PensionInboxViewModel.this;
            Object obj3 = "";
            if (userEntity == null || (personalDetails2 = userEntity.getPersonalDetails()) == null || (firstName = personalDetails2.getFirstName()) == null || (obj2 = StringsKt.firstOrNull(firstName)) == null) {
                obj2 = "";
            }
            if (userEntity != null && (personalDetails = userEntity.getPersonalDetails()) != null && (lastName = personalDetails.getLastName()) != null && (firstOrNull = StringsKt.firstOrNull(lastName)) != null) {
                obj3 = firstOrNull;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(obj2);
            sb.append(obj3);
            pensionInboxViewModel.userInitials = sb.toString();
            return Unit.INSTANCE;
        }
    }

    public final void onIntent(PensionInboxIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, PensionInboxIntent.RefreshConversations.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PensionInboxViewModel$onIntent$1(this, null), 3, null);
            return;
        }
        if (intent instanceof PensionInboxIntent.LoadMessages) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PensionInboxViewModel$onIntent$2(this, intent, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, PensionInboxIntent.NavigateBack.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PensionInboxViewModel$onIntent$3(this, null), 3, null);
        } else {
            if (!(intent instanceof PensionInboxIntent.SendNewMessage)) {
                throw new NoWhenBranchMatchedException();
            }
            PensionInboxIntent.SendNewMessage sendNewMessage = (PensionInboxIntent.SendNewMessage) intent;
            sendNewMessage(sendNewMessage.getConversation(), sendNewMessage.getMessage());
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getConversations() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PensionInboxViewModel$getConversations$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getMessages(PensionConversationEntity conversation) {
        PensionInboxViewModel pensionInboxViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pensionInboxViewModel), null, null, new PensionInboxViewModel$getMessages$1(this, conversation, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pensionInboxViewModel), null, null, new PensionInboxViewModel$getMessages$2(this, conversation, null), 3, null);
    }

    private final void sendNewMessage(PensionConversationEntity conversation, String message) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new PensionInboxViewModel$sendNewMessage$1(this, conversation, message, null), 3, null);
    }
}
