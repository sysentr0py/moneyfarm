package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.pension.GetOrCreateSippResult;
import com.moneyfarm.core.interactors.pension.GetSippResult;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.user.TermsAndConditionsStatusEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.sections.pension.add.AddPensionEvent;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import com.onfido.android.sdk.capture.ui.camera.CaptureActivity;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel$confirmFctRequests$1", f = "AddPensionViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 11, 11, 11, 11, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13}, l = {377, 385, 392, TypedValues.CycleType.TYPE_VISIBILITY, 404, 410, 411, 418, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 426, OnfidoActivity.ONFIDO_RECREATE, 437, CaptureActivity.RESULT_EXIT_USER_FLOW, 457}, m = "invokeSuspend", n = {"neededPermission", "neededPermission", "this_$iv", "it$iv", g.h, "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-AddPensionViewModel$confirmFctRequests$1$2", "neededPermission", "errorOccurred", "$this$forEach$iv", "element$iv", "request", "$i$f$forEach", "$i$a$-forEach-AddPensionViewModel$confirmFctRequests$1$3", "neededPermission", "errorOccurred", "neededPermission", "errorOccurred", OnfidoLauncher.KEY_RESULT, "neededPermission", "errorOccurred", OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$confirmFctRequests$1$5", "neededPermission", "errorOccurred", OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-AddPensionViewModel$confirmFctRequests$1$5", "neededPermission", "errorOccurred", "fctCount", "neededPermission", "errorOccurred", "fctCount", "neededPermission", "errorOccurred", "fctCount", "sippAccounts", "neededPermission", "errorOccurred", "fctCount", "neededPermission", "errorOccurred", "fctCount", "sippAccounts", "neededPermission", "errorOccurred", "fctCount", "sippAccounts", "hasAcceptedTnC", "neededPermission", "errorOccurred", "fctCount", "sippAccounts", "hasAcceptedTnC"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$confirmFctRequests$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$confirmFctRequests$1(AddPensionViewModel addPensionViewModel, Continuation<? super AddPensionViewModel$confirmFctRequests$1> continuation) {
        super(2, continuation);
        this.this$0 = addPensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddPensionViewModel$confirmFctRequests$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddPensionViewModel$confirmFctRequests$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x030e, code lost:
    
        if (r9.emit(r2, r17) == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x021f, code lost:
    
        if (r11 == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01b2, code lost:
    
        if (r4.emit(r7, r17) == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x013f, code lost:
    
        if (r6 == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x050d, code lost:
    
        if (r2 == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x04c5, code lost:
    
        if (r8 == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x03c2, code lost:
    
        if (r7 == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x033e, code lost:
    
        if (r3.emit(r9, r17) == r1) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0298, code lost:
    
        if (r2.emit(com.moneyfarm.sections.pension.add.AddPensionEvent.Error.INSTANCE, r17) == r1) goto L149;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x029c  */
    /* JADX WARN: Type inference failed for: r8v47, types: [int] */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x021f -> B:108:0x0223). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserSignatureEntity.Permission permission;
        UserSignatureEntity userSignatureEntity;
        UserSignatureRepository userSignatureRepository;
        Object postUserSignatureAddPermissions;
        List<String> permissions2;
        Ref.BooleanRef booleanRef;
        Iterator it;
        Iterable iterable;
        AddPensionViewModel addPensionViewModel;
        UserSignatureEntity.Permission permission2;
        int i;
        MutableSharedFlow mutableSharedFlow;
        UserSignatureEntity userSignatureEntity2;
        int size;
        MutableStateFlow mutableStateFlow;
        Ref.BooleanRef booleanRef2;
        UserSignatureEntity.Permission permission3;
        PensionRepository pensionRepository;
        Object findCheckAndTransferRequests;
        Ref.BooleanRef booleanRef3;
        UserSignatureEntity.Permission permission4;
        PensionRepository pensionRepository2;
        Object confirmFindCheckAndTransferRequest;
        Either either;
        List list;
        AddPensionViewModel addPensionViewModel2;
        MutableStateFlow mutableStateFlow2;
        List items;
        MutableSharedFlow mutableSharedFlow2;
        MutableSharedFlow mutableSharedFlow3;
        List list2;
        UserDataSource userDataSource;
        Object accounts;
        Ref.BooleanRef booleanRef4;
        UserSignatureEntity.Permission permission5;
        UserDataSource userDataSource2;
        Object accounts2;
        PensionsUseCase pensionsUseCase;
        Object sippApplication;
        int i2;
        GetSippResult getSippResult;
        int countFor;
        UserDataSource userDataSource3;
        Object userTermsAndConditionsStatus;
        ?? r8;
        PensionsUseCase pensionsUseCase2;
        Object orCreateSippApplicationId;
        int i3;
        Object createDraftPortfolio;
        GetOrCreateSippResult getOrCreateSippResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = 0;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                permission = UserSignatureEntity.Permission.SippFct;
                userSignatureEntity = this.this$0.signature;
                if (userSignatureEntity == null || (permissions2 = userSignatureEntity.getPermissions()) == null || !permissions2.contains(permission.getKey())) {
                    userSignatureRepository = this.this$0.userSignatureRepository;
                    this.L$0 = permission;
                    this.label = 1;
                    postUserSignatureAddPermissions = userSignatureRepository.postUserSignatureAddPermissions(UserSignatureEntity.INSTANCE.getPermissions(permission), this);
                    break;
                }
                Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
                List<FindCheckTransferEntity> value = this.this$0.m19999getCurrentRequests().getValue();
                AddPensionViewModel addPensionViewModel3 = this.this$0;
                booleanRef = booleanRef5;
                it = value.iterator();
                iterable = value;
                addPensionViewModel = addPensionViewModel3;
                permission2 = permission;
                i = 0;
                if (it.hasNext()) {
                    Object next = it.next();
                    FindCheckTransferEntity findCheckTransferEntity = (FindCheckTransferEntity) next;
                    pensionRepository2 = addPensionViewModel.pensionRepository;
                    String uuid = findCheckTransferEntity.getId().toString();
                    Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission2);
                    this.L$1 = booleanRef;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iterable);
                    this.L$3 = addPensionViewModel;
                    this.L$4 = it;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(next);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(findCheckTransferEntity);
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 3;
                    confirmFindCheckAndTransferRequest = pensionRepository2.confirmFindCheckAndTransferRequest(uuid, this);
                    break;
                } else if (!booleanRef.element) {
                    size = this.this$0.m19999getCurrentRequests().getValue().size();
                    mutableStateFlow = this.this$0._currentRequests;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.I$0 = size;
                    this.label = 8;
                    if (mutableStateFlow.emit(CollectionsKt.emptyList(), this) != coroutine_suspended) {
                        booleanRef2 = booleanRef;
                        permission3 = permission2;
                        list2 = this.this$0.navigationHistory;
                        list2.clear();
                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                            userDataSource2 = this.this$0.userDataSource;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(permission3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                            this.I$0 = size;
                            this.label = 9;
                            accounts2 = userDataSource2.getAccounts(this);
                            break;
                        } else {
                            userDataSource = this.this$0.userDataSource;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(permission3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                            this.I$0 = size;
                            this.label = 11;
                            accounts = userDataSource.getAccounts(this);
                            if (accounts != coroutine_suspended) {
                                UserSignatureEntity.Permission permission6 = permission3;
                                booleanRef4 = booleanRef2;
                                permission5 = permission6;
                                List list3 = (List) ((Either) accounts).getOrNull();
                                countFor = list3 == null ? isNotAttached.countFor((List<AccountEntity>) list3, PortfolioTypeEntity.SIPP) : 0;
                                if (countFor <= 0) {
                                    this.this$0.navigateTo(new AddPensionState.TransferInProgressSIPP(false, size));
                                    return Unit.INSTANCE;
                                }
                                userDataSource3 = this.this$0.userDataSource;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(permission5);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef4);
                                this.I$0 = size;
                                this.I$1 = countFor;
                                this.label = 12;
                                userTermsAndConditionsStatus = userDataSource3.getUserTermsAndConditionsStatus(this);
                                break;
                            }
                        }
                    }
                } else {
                    pensionRepository = this.this$0.pensionRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 4;
                    findCheckAndTransferRequests = pensionRepository.getFindCheckAndTransferRequests(FindCheckTransferEntity.Status.DRAFT.getKey(), this);
                    if (findCheckAndTransferRequests != coroutine_suspended) {
                        booleanRef3 = booleanRef;
                        permission4 = permission2;
                        either = (Either) findCheckAndTransferRequests;
                        if (either instanceof Either.Left) {
                            if (!(either instanceof Either.Right)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getOrNull();
                            if (paginateEntity == null || (items = paginateEntity.getItems()) == null) {
                                list = null;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : items) {
                                    if (((FindCheckTransferEntity) obj2).getStatus() == FindCheckTransferEntity.Status.DRAFT) {
                                        arrayList.add(obj2);
                                    }
                                }
                                list = arrayList;
                            }
                            addPensionViewModel2 = this.this$0;
                            List list4 = list;
                            if (list4 != null && !list4.isEmpty()) {
                                mutableStateFlow2 = addPensionViewModel2._currentRequests;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(permission4);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                                this.L$3 = addPensionViewModel2;
                                this.L$4 = list;
                                this.I$0 = 0;
                                this.label = 6;
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        mutableSharedFlow2 = this.this$0._event;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(permission4);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                        this.label = 5;
                        break;
                    }
                }
                return coroutine_suspended;
            case 1:
                permission = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                postUserSignatureAddPermissions = obj;
                Either either2 = (Either) postUserSignatureAddPermissions;
                AddPensionViewModel addPensionViewModel4 = this.this$0;
                if (either2.isRight()) {
                    userSignatureEntity2 = addPensionViewModel4.signature;
                    if (userSignatureEntity2 != null) {
                        addPensionViewModel4.signature = UserSignatureEntity.copy$default(userSignatureEntity2, null, null, null, CollectionsKt.plus((Collection<? extends String>) userSignatureEntity2.getPermissions(), permission.getKey()), 7, null);
                    }
                }
                AddPensionViewModel addPensionViewModel5 = this.this$0;
                if (either2.isLeft()) {
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either2).getValue();
                    mutableSharedFlow = addPensionViewModel5._event;
                    AddPensionEvent.Error error = AddPensionEvent.Error.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 2;
                    break;
                }
                Ref.BooleanRef booleanRef52 = new Ref.BooleanRef();
                List<FindCheckTransferEntity> value2 = this.this$0.m19999getCurrentRequests().getValue();
                AddPensionViewModel addPensionViewModel32 = this.this$0;
                booleanRef = booleanRef52;
                it = value2.iterator();
                iterable = value2;
                addPensionViewModel = addPensionViewModel32;
                permission2 = permission;
                i = 0;
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            case 2:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 3:
                i = this.I$0;
                it = (Iterator) this.L$4;
                addPensionViewModel = (AddPensionViewModel) this.L$3;
                iterable = (Iterable) this.L$2;
                booleanRef = (Ref.BooleanRef) this.L$1;
                permission2 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                confirmFindCheckAndTransferRequest = obj;
                Either either3 = (Either) confirmFindCheckAndTransferRequest;
                if (either3 instanceof Either.Left) {
                    booleanRef.element = true;
                } else if (!(either3 instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            case 4:
                Ref.BooleanRef booleanRef6 = (Ref.BooleanRef) this.L$1;
                UserSignatureEntity.Permission permission7 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef3 = booleanRef6;
                permission4 = permission7;
                findCheckAndTransferRequests = obj;
                either = (Either) findCheckAndTransferRequests;
                if (either instanceof Either.Left) {
                }
                break;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                i4 = this.I$0;
                list = (List) this.L$4;
                addPensionViewModel2 = (AddPensionViewModel) this.L$3;
                either = (Either) this.L$2;
                booleanRef3 = (Ref.BooleanRef) this.L$1;
                permission4 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableSharedFlow3 = addPensionViewModel2._event;
                AddPensionEvent.UpdatedRequestList updatedRequestList = new AddPensionEvent.UpdatedRequestList(list);
                this.L$0 = SpillingKt.nullOutSpilledVariable(permission4);
                this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                this.L$3 = SpillingKt.nullOutSpilledVariable(list);
                this.L$4 = null;
                this.I$0 = i4;
                this.label = 7;
                break;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 8:
                size = this.I$0;
                booleanRef2 = (Ref.BooleanRef) this.L$1;
                permission3 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                list2 = this.this$0.navigationHistory;
                list2.clear();
                if (!FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                }
                return coroutine_suspended;
            case 9:
                size = this.I$0;
                booleanRef2 = (Ref.BooleanRef) this.L$1;
                permission3 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                accounts2 = obj;
                List list5 = (List) ((Either) accounts2).getOrNull();
                int countFor2 = list5 != null ? isNotAttached.countFor((List<AccountEntity>) list5, PortfolioTypeEntity.SIPP) : 0;
                if (countFor2 > 0) {
                    this.this$0.navigateTo(new AddPensionState.TransferInProgressSIPP(false, size));
                    return Unit.INSTANCE;
                }
                pensionsUseCase = this.this$0.pensionsUseCase;
                this.L$0 = SpillingKt.nullOutSpilledVariable(permission3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef2);
                this.I$0 = size;
                this.I$1 = countFor2;
                this.label = 10;
                sippApplication = pensionsUseCase.getSippApplication(this);
                if (sippApplication != coroutine_suspended) {
                    i2 = size;
                    getSippResult = (GetSippResult) sippApplication;
                    if (!Intrinsics.areEqual(getSippResult, GetSippResult.Failed.INSTANCE)) {
                        this.this$0.navigateTo(new AddPensionState.ErrorDraftApplication(false));
                    } else if (getSippResult instanceof GetSippResult.Success) {
                        this.this$0.navigateTo(new AddPensionState.TransferInProgressNoSIPP(false, i2, ((GetSippResult.Success) getSippResult).getApplicationId()));
                    } else {
                        if (!Intrinsics.areEqual(getSippResult, GetSippResult.NoApplication.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.navigateTo(new AddPensionState.TransferInProgressNoSIPP(false, i2, null));
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            case 10:
                i2 = this.I$0;
                ResultKt.throwOnFailure(obj);
                sippApplication = obj;
                getSippResult = (GetSippResult) sippApplication;
                if (!Intrinsics.areEqual(getSippResult, GetSippResult.Failed.INSTANCE)) {
                }
                return Unit.INSTANCE;
            case 11:
                size = this.I$0;
                Ref.BooleanRef booleanRef7 = (Ref.BooleanRef) this.L$1;
                UserSignatureEntity.Permission permission8 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef4 = booleanRef7;
                permission5 = permission8;
                accounts = obj;
                List list32 = (List) ((Either) accounts).getOrNull();
                if (list32 == null) {
                }
                if (countFor <= 0) {
                }
                break;
            case 12:
                int i5 = this.I$1;
                int i6 = this.I$0;
                booleanRef4 = (Ref.BooleanRef) this.L$1;
                UserSignatureEntity.Permission permission9 = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                countFor = i5;
                size = i6;
                permission5 = permission9;
                userTermsAndConditionsStatus = obj;
                Either either4 = (Either) userTermsAndConditionsStatus;
                if (either4 instanceof Either.Left) {
                    r8 = 0;
                } else {
                    if (!(either4 instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r8 = ((TermsAndConditionsStatusEntity) ((Either.Right) either4).getValue()).getAccepted();
                }
                if (r8 == 0) {
                    final AddPensionViewModel addPensionViewModel6 = this.this$0;
                    Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionViewModel$confirmFctRequests$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invokeSuspend$lambda$6;
                            invokeSuspend$lambda$6 = AddPensionViewModel$confirmFctRequests$1.invokeSuspend$lambda$6(AddPensionViewModel.this);
                            return invokeSuspend$lambda$6;
                        }
                    };
                    final AddPensionViewModel addPensionViewModel7 = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef4);
                    this.I$0 = size;
                    this.I$1 = countFor;
                    this.I$2 = r8;
                    this.label = 13;
                    createDraftPortfolio = addPensionViewModel6.createDraftPortfolio(function0, new Function1() { // from class: com.moneyfarm.sections.pension.add.AddPensionViewModel$confirmFctRequests$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            Unit invokeSuspend$lambda$7;
                            invokeSuspend$lambda$7 = AddPensionViewModel$confirmFctRequests$1.invokeSuspend$lambda$7(AddPensionViewModel.this, (String) obj3);
                            return invokeSuspend$lambda$7;
                        }
                    }, this);
                    break;
                } else {
                    pensionsUseCase2 = this.this$0.pensionsUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(booleanRef4);
                    this.I$0 = size;
                    this.I$1 = countFor;
                    this.I$2 = r8;
                    this.label = 14;
                    orCreateSippApplicationId = pensionsUseCase2.getOrCreateSippApplicationId(this);
                    if (orCreateSippApplicationId != coroutine_suspended) {
                        i3 = size;
                        getOrCreateSippResult = (GetOrCreateSippResult) orCreateSippApplicationId;
                        if (!Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.CreateApplicationFailed.INSTANCE) || Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE)) {
                            this.this$0.navigateTo(new AddPensionState.TransferInProgressNoSIPP(false, i3, null));
                        } else {
                            if (!(getOrCreateSippResult instanceof GetOrCreateSippResult.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.this$0.navigateTo(new AddPensionState.TransferInProgressNoSIPP(false, i3, ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId()));
                        }
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            case 13:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 14:
                i3 = this.I$0;
                ResultKt.throwOnFailure(obj);
                orCreateSippApplicationId = obj;
                getOrCreateSippResult = (GetOrCreateSippResult) orCreateSippApplicationId;
                if (Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.CreateApplicationFailed.INSTANCE)) {
                    break;
                }
                this.this$0.navigateTo(new AddPensionState.TransferInProgressNoSIPP(false, i3, null));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$6(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.navigateTo(new AddPensionState.ErrorDraftApplication(false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$7(AddPensionViewModel addPensionViewModel, String str) {
        addPensionViewModel.navigateTo(new AddPensionState.TransferInProgressMiniJourney(false, str));
        return Unit.INSTANCE;
    }
}
