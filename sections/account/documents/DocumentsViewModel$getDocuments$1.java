package com.moneyfarm.sections.account.documents;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.Document;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.documents.DocumentsUIModel;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
/* compiled from: DocumentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.documents.DocumentsViewModel$getDocuments$1", f = "DocumentsViewModel.kt", i = {0, 1, 1}, l = {32, 37}, m = "invokeSuspend", n = {"elements", "elements", "documentsLegacy"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class DocumentsViewModel$getDocuments$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DocumentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentsViewModel$getDocuments$1(DocumentsViewModel documentsViewModel, Continuation<? super DocumentsViewModel$getDocuments$1> continuation) {
        super(2, continuation);
        this.this$0 = documentsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DocumentsViewModel$getDocuments$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DocumentsViewModel$getDocuments$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00bc A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x010c A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0147 A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x016c A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0190 A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x014d A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0112 A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5 A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:7:0x0018, B:8:0x00b6, B:10:0x00bc, B:11:0x00d5, B:13:0x010c, B:14:0x0128, B:16:0x0147, B:17:0x0163, B:19:0x016c, B:20:0x0187, B:22:0x0190, B:23:0x01ab, B:27:0x014d, B:28:0x0112, B:29:0x00c5, B:31:0x00c9, B:32:0x01ba, B:33:0x01bf, B:37:0x0029, B:38:0x005b, B:40:0x005f, B:42:0x0067, B:43:0x0074, B:45:0x007a, B:48:0x0089, B:51:0x008f, B:54:0x0097, B:61:0x009b, B:62:0x009f, B:68:0x0044), top: B:2:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Datamanager datamanager;
        ArrayList arrayList;
        ArrayList arrayList2;
        UserRepository userRepository;
        List list;
        List filterNotNull;
        String label;
        Either either;
        List emptyList;
        List accountStatements;
        List accountDocuments;
        List pipDocuments;
        List lifeInsuranceDocuments;
        MutableLiveData mutableLiveData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableLiveData = this.this$0.mDocumentsLiveData;
            mutableLiveData.setValue(new LiveDataResult.ErrorException(e));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList3 = new ArrayList();
            mutableLiveData2 = this.this$0.mDocumentsLiveData;
            mutableLiveData2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            datamanager = this.this$0.datamanager;
            this.L$0 = arrayList3;
            this.label = 1;
            Object legacyDocuments = datamanager.getLegacyDocuments(this);
            if (legacyDocuments == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList = arrayList3;
            obj = legacyDocuments;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$1;
                arrayList = (ArrayList) this.L$0;
                ResultKt.throwOnFailure(obj);
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    emptyList = (List) ((Either.Right) either).getValue();
                } else if (either instanceof Either.Left) {
                    emptyList = CollectionsKt.emptyList();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                accountStatements = this.this$0.getAccountStatements(list, emptyList);
                accountDocuments = this.this$0.getAccountDocuments(list, emptyList);
                pipDocuments = this.this$0.getPipDocuments(list, emptyList);
                lifeInsuranceDocuments = this.this$0.getLifeInsuranceDocuments(emptyList);
                arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12740getAccountDocumentsAccountStatementsCaptionJxLJQgU(), new MfSParam[0])));
                if (accountStatements.isEmpty()) {
                    arrayList.addAll(accountStatements);
                } else {
                    arrayList.add(new DocumentsUIModel.Placeholder(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12741getAccountDocumentsAccountStatementsEmptyJxLJQgU(), new MfSParam[0])));
                }
                arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12733getAccountDocumentsAccountDocumentsCaptionJxLJQgU(), new MfSParam[0])));
                if (accountDocuments.isEmpty()) {
                    arrayList.addAll(accountDocuments);
                } else {
                    arrayList.add(new DocumentsUIModel.Placeholder(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12734getAccountDocumentsAccountDocumentsEmptyJxLJQgU(), new MfSParam[0])));
                }
                if (!pipDocuments.isEmpty()) {
                    arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12736getAccountDocumentsAccountPIPCaptionJxLJQgU(), new MfSParam[0])));
                    arrayList.addAll(pipDocuments);
                }
                if (!lifeInsuranceDocuments.isEmpty()) {
                    arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12735getAccountDocumentsAccountLifeInsuranceCaptionJxLJQgU(), new MfSParam[0])));
                    arrayList.addAll(lifeInsuranceDocuments);
                }
                mutableLiveData3 = this.this$0.mDocumentsLiveData;
                mutableLiveData3.setValue(new LiveDataResult.Success(arrayList));
                return Unit.INSTANCE;
            }
            arrayList = (ArrayList) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List list2 = (List) obj;
        if (list2 == null || (filterNotNull = CollectionsKt.filterNotNull(list2)) == null) {
            arrayList2 = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : filterNotNull) {
                Document document = (Document) obj2;
                if (document.getType() != Document.Type.Invoice && (label = getReadableAddress.getLabel(document)) != null && label.length() > 0) {
                    arrayList4.add(obj2);
                }
            }
            arrayList2 = arrayList4;
        }
        userRepository = this.this$0.userRepository;
        this.L$0 = arrayList;
        this.L$1 = arrayList2;
        this.label = 2;
        obj = userRepository.getDocuments(null, this);
        if (obj != coroutine_suspended) {
            list = arrayList2;
            either = (Either) obj;
            if (!(either instanceof Either.Right)) {
            }
            accountStatements = this.this$0.getAccountStatements(list, emptyList);
            accountDocuments = this.this$0.getAccountDocuments(list, emptyList);
            pipDocuments = this.this$0.getPipDocuments(list, emptyList);
            lifeInsuranceDocuments = this.this$0.getLifeInsuranceDocuments(emptyList);
            arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12740getAccountDocumentsAccountStatementsCaptionJxLJQgU(), new MfSParam[0])));
            if (accountStatements.isEmpty()) {
            }
            arrayList.add(new DocumentsUIModel.Header(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12733getAccountDocumentsAccountDocumentsCaptionJxLJQgU(), new MfSParam[0])));
            if (accountDocuments.isEmpty()) {
            }
            if (!pipDocuments.isEmpty()) {
            }
            if (!lifeInsuranceDocuments.isEmpty()) {
            }
            mutableLiveData3 = this.this$0.mDocumentsLiveData;
            mutableLiveData3.setValue(new LiveDataResult.Success(arrayList));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
